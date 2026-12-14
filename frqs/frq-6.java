// QUESTION 1
for(String Str : words) {
  if(str.substring(str.length - 3).equals("ing")) {
    System.out.println(str);
  }
}

// QUESTION 2
// PART A
public double computeBonusThreshold() {
  int sum = 0;
  int max = itemsSold[0];
  int min = itemsSold[0];
  for(int i = 0; i < itemsSold.length; i++) {
    sum += itemsSold[i];
    if(itemsSold[i] > max) {
      max = itemsSold[i];
    }
    if(itemsSold[i] < min) {
      min = itemsSold[i];
    }
  }
  sum -= min;
  sum -= max;
  return sum / (double)(itemsSold.length - 2); 
}

// PART B
public void computeWages(double fixedWage, double perItemWage) {
  double bonusThreshold = computeBonusThreshold();
  for(int i = 0; i < itemsSold.length; i++) {
    double normalWage = fixedWage + perItemWage * itemsSold[i];
    if(itemsSold[i] > bonusThreshold) {
      wages[i] = normalWage * 1.1;
    } else {
      wages[i] = normalWage;
    }
  }
}









