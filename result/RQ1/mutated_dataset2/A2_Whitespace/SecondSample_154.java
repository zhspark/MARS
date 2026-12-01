    public class StarWarsOpening {   
        public static void main(String[] args) {   
            Scanner scanner = new Scanner(System.in);   
           
            while(scanner.hasNextLine()){   
                String[] initial = scanner.nextLine().split(" ");   
                int i = Integer.parseInt(initial[0]);   
                int w = Integer.parseInt(initial[1]);   
                int count = 0;   
                while(scanner.hasNextLine()){   
                    String line = scanner.nextLine();   
                   
                    if(line.isEmpty()){   
                        System.out.println();   
                        break;   
                    }   
                   
                    String[] words = line.split(" ");   
                    String formattedLine = "";   
                   
                    while(true){   
                        int remainingChars = w;   
                        formattedLine = "";   
                        for(int j = count; j < words.length; j++){   
                            String word = words[j];   
                            if(word.length() <= remainingChars){   
                                formattedLine += word;   
                                remainingChars -= word.length();   
                                if(remainingChars > 0){   
                                    formattedLine += " ";   
                                    remainingChars--;   
                                }   
                            }   
                            else{   
                                break;   
                            }   
                        }   
                       
                        int extraSpaces = remainingChars;   
                        int spacesBetweenWords = 0;   
                        if(count == 0){   
                            spacesBetweenWords = extraSpaces / (formattedLine.split(" ").length - 1);   
                            extraSpaces = extraSpaces % (formattedLine.split(" ").length - 1);   
                        }   
                        else{   
                            spacesBetweenWords = extraSpaces / (formattedLine.split(" ").length - 1);   
                            extraSpaces = extraSpaces % (formattedLine.split(" ").length - 1);   
                            spacesBetweenWords++;   
                        }   
                       
                        String[] wordsInLine = formattedLine.split(" ");   
                        String justifiedLine = "";   
                       
                        for(int j = 0; j < wordsInLine.length - 1; j++){   
                            justifiedLine += wordsInLine[j] + new String(new char[spacesBetweenWords]).replace("\0", " ");   
                            if(extraSpaces > 0){   
                                justifiedLine += " ";   
                                extraSpaces--;   
                            }   
                        }   
                        justifiedLine += wordsInLine[wordsInLine.length - 1];   
                       
                        System.out.println(new String(new char[i]).replace("\0", " ") + justifiedLine);   
                       
                        count += wordsInLine.length;   
                        if(count >= words.length){   
                            count = 0;   
                            i--;   
                            w += 2;   
                            break;   
                        }   
                    }   
                }   
            }   
        }   
    }   


