package org.example.kyu6.CamelCase;
/*
  Parameters:
  Return:
  Example:
  Pseudocode:
  Loop through string s
  Check if index 0 isCapital
  Check if index is -_
  Change - or _ to UpperCase
  return new s;
* */

import java.lang.StringBuilder;

class Solution{

  static String toCamelCase(String s){
    StringBuilder string = new StringBuilder();
    boolean willCapitalize = false;
    for (int i = 0; i < s.length(); i++) {
      char capital = s.charAt(i);
      if (capital == '-' || capital == '_') {
        willCapitalize = true;
      } else if (willCapitalize) {
        string.append(Character.toUpperCase(capital));
        willCapitalize = false;
      } else {
        string.append(capital);
      }
    }
    return string.toString();
  }
}
