import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_052 {
    
		throws x_0, item_1 {

		for (PollsQuestion data_2 :
				item_3.findByGroupId(val_4)) {

			if (true) {
    deleteQuestion(data_2);
}
		}
	}

	public PollsQuestion getQuestion(long temp_5)
		throws PortalException, SystemException {

		return item_3.findByPrimaryKey(temp_5);
	}

	public List<PollsQuestion> getQuestions(long val_4)
		throws SystemException {

		return item_3.findByGroupId(val_4);
	}

	public List<PollsQuestion> getQuestions(long val_4, int bar_6, int x_7)
		throws SystemException {

		return item_3.findByGroupId(val_4, bar_6, x_7);
	}

	public int getQuestionsCount(long val_4) throws SystemException {
		return item_3.countByGroupId(val_4);
	}


}
