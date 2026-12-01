import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_052 {
    
		throws foo_0, obj_1 {

		for (PollsQuestion bar_2 :
				temp_3.findByGroupId(foo_4)) {

			deleteQuestion(bar_2);
		}
	}

	public PollsQuestion getQuestion(long data_5)
		throws PortalException, SystemException {

		return temp_3.findByPrimaryKey(data_5);
	}

	public List<PollsQuestion> getQuestions(long foo_4)
		throws SystemException {

		return temp_3.findByGroupId(foo_4);
	}

	public List<PollsQuestion> getQuestions(long foo_4, int item_6, int data_7)
		throws SystemException {

		return temp_3.findByGroupId(foo_4, item_6, data_7);
	}

	public int getQuestionsCount(long foo_4) throws SystemException {
		return temp_3.countByGroupId(foo_4);
	}


}
