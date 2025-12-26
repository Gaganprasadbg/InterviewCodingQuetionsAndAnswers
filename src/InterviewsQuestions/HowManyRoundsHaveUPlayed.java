package InterviewsQuestions;

public class HowManyRoundsHaveUPlayed {

	/* Basically what question is ?
	 * -- here lets thing u are playing one chess game and duration of this game is 15 min for each 
	 * conditions as follows
	 * --lets say u came at 9:16 am now u are not eligible to play game because it already started 
	 * -- if u exit at 10:14 then u didn't played one game because always games ends at 15 min
	 * 
	 *  now for example u come at 9:14 and exist at 10:16 calculate how many round have u played?
	 * 
	 */
	
	public static void main(String[] args) {
		String startTime = "9:14";
		String endTime = "10:16";
		
		int startInMin = getInMinute(startTime);
		int endTimeInMin = getInMinute(endTime);
		
		int roundUpStart = ((startInMin+15-1)/15)*15;
		int roundDownEnd = (endTimeInMin/15)*15;
		
		if(roundDownEnd<roundUpStart) {
			System.out.println("Not Valid");
			return;
		}
		
		int ans = (roundDownEnd-roundUpStart)/15;
		System.out.println(ans);
	}
	
	public static int getInMinute(String time) {
		String arr[] = time.split(":");
		int hr=Integer.parseInt(arr[0]);
		int min=Integer.parseInt(arr[1]);
		return hr*60+min;
	}
}

/*
 * Steps as follows
 * --first will split time and get time in minute format means 9hr*60min + 16 min
 * --will follow same for both start and end time
 * --will round up start time up to nearest 15 min time by using formula ((timeinmin + 15-1)/15)*15
 * 
 * --will round down end time to nearest 15 min time by using (endtimeInMin/15)*15 
 */
