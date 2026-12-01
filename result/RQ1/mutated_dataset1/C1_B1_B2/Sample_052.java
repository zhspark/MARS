import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_052 {
    
		throws item_0, temp_1 {

		for (PollsQuestion x_2 :
				x_3.findByGroupId(obj_4)) {

			deleteQuestion(x_2);
		}
	}

	public PollsQuestion getQuestion(long temp_5)
		throws PortalException, SystemException {
        int unused_var_38 = 3 * 7;


		return x_3.findByPrimaryKey(temp_5);
	}

	public List<PollsQuestion> getQuestions(long obj_4)
		throws SystemException {

		return x_3.findByGroupId(obj_4);
	}

	public List<PollsQuestion> getQuestions(long obj_4, int x_6, int x_7)
		throws SystemException {

		return x_3.findByGroupId(obj_4, x_6, x_7);
	}

	public int getQuestionsCount(long obj_4) throws SystemException {
		return x_3.countByGroupId(obj_4);
	}


}
