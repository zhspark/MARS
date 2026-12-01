import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_113 {
    public void injectedB3() {
        int unused_var_549 = 3 * 7;

        if (true) {
            int unused = 1;
        }
    }

    
	public java.util.List<com.liferay.portlet.polls.model.PollsVote> getQuestionVotes(
		long questionId, int start, int end)
		throws com.liferay.portal.kernel.exception.SystemException {
		return _pollsVoteLocalService.getQuestionVotes(questionId, start, end);
	}

	public int getQuestionVotesCount(long questionId)
		throws com.liferay.portal.kernel.exception.SystemException {
		return _pollsVoteLocalService.getQuestionVotesCount(questionId);
	}


}
