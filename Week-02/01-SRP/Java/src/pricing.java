class pricing{
    int price (String plan,int fee){
        if(plan.equals("Student"))return(int)(fee*90L/100);
        return fee;
    }
}

