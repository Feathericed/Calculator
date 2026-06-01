package com.example.calculator;

import java.util.ArrayList;
import java.util.List;

public class CalcLogic {
    private List <String>history =  new ArrayList<>();
    private String line;
     public String getHistory(){
        String rtn ="";
         for (String item : history){
             rtn= item + "\n" + rtn;
         }
        return rtn;
    }
    void push (String value) {
        history.add(value);
        return;
    }
    void setLine(String inp){
        line = inp;
    }
    int calculate() {
        char [] items= line.toCharArray();
        int rtn=0;
        int lastitem=0;
        int flag = 0;
        for(char item: items){
            if (item ==61)
                return rtn;
            if (item == 43)//+
                flag = 1;
            else if(item == 45)// -
                flag = 2;
            else if( item == 47) // /
                flag = 3;
            else if (item == 42){
                flag = 4;
            }else if (item>47 && item <58){
                if (flag ==1 || flag ==0)
                    rtn += (item-48);
                else if (flag==2)
                    rtn -= (item-48);
                else if (flag==3)
                    rtn /= (item-48);
                else if (flag==4)
                    rtn *= (item-48);
                flag=0;
            }

        }
        return 0;
    }
}
