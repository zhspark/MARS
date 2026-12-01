# MARS: Metamorphic Analysis of Readability Scorers

Title:Finding Hidden Failures in Code Readability Scorers through Syntax-Guided Metamorphic Testing

## 1. Folders Introduction
- [`MARS/src/`](https://github.com/zhspark/MARS/tree/master/src)This folder contains the three core modules and one feature of MARS.
- [`MARS/data/`](https://github.com/zhspark/MARS/tree/master/data)This folder stores the datasets used in the experiments.
- [`MARS/result/`](https://github.com/zhspark/MARS/tree/master/result)This folder holds the final experimental results.
- [`MARS/scripts/`](https://github.com/zhspark/MARS/tree/master/scripts)This folder contains the scripts for data processing used in the paper.
- [`MARS/scalabrino_scoring_tool/`](https://github.com/zhspark/MARS/tree/master/scalabrino_scoring_tool)This folder contains the tool for the Scalabrino scoring implementation.
- [`MARS/main_result/`](https://github.com/zhspark/MARS/tree/master/main_result)This folder stores the results generated for experiment reproduction when running main.py.

## 2. Environment Requirements
You need to deploy the following large language models locally using Ollama on your machine.
| Model | Ollama tag |
|-------|------------|
| Qwen2.5 | `qwen2.5:7b` |
| Llama 3.1 | `llama3.1:8b` |
| GLM-4 | `glm4:9b` |
| Gemma 2 | `gemma2:9b` |
```sh
ollama pull qwen2.5:7b
```
```sh
```sh
ollama pull llama3.1:8b
```
```sh
ollama pull glm4:9b
```
```sh
ollama pull gemma2:9b
```
Then you need to install the dependencies listed in `requirements.txt`.
```sh
pip install -r requirements.txt
```
## 3. Execution commands

You can reproduce the experimental results conveniently by running the following command.
```sh
python main.py
```
Dataset 1 is used by default. Specify the argument if you want to use Dataset 2.
```sh
python main.py --dataset 2
```
Once the execution completes, the results will be saved in the `main_result` directory.
