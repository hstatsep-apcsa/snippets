public static void longestStreak(String str){
  String letter = str.substring(i,i+1);
  int maxStreak = 1;
  int currentStreak = 1;

  // iterate through every letter except the first
  for(int i = 1; i < str.length(); i++){
    if(str.substring(i,i+1).equals(str.substring(i-1,i))){ // repeat
      currentStreak++;
    } else {
      currentStreak = 1;
    }
    if(currentStreak > maxStreak){ // found new max
      maxStreak = currentStreak;
      letter = str.substring(i,i+1);
    }
  }

  System.out.println(letter + " " + maxStreak);
}
