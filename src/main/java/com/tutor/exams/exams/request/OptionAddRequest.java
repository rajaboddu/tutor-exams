package com.tutor.exams.exams.request;

public class OptionAddRequest {

     private char optionNo; 
     private String optionValue;
      private boolean ifAnswer;

      public char getOptionNo() {
          return optionNo;
      }
      public void setOptionNo(char optionNo) {
          this.optionNo = optionNo;
      }
      public String getOptionValue() {
          return optionValue;
      }
      public void setOptionValue(String optionValue) {
          this.optionValue = optionValue;
      }
      public boolean isIfAnswer() {
          return ifAnswer;
      }
      public void setIfAnswer(boolean ifAnswer) {
          this.ifAnswer = ifAnswer;
      }

}
