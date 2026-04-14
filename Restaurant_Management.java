import java.util.*;
public class Restaurant_Management
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int vstr, tvstr=0, nvstr, tnvstr=0, vfd, tvfd=0, nvfd, tnvfd=0, fd, tfd=0, amt=0, 
        tamt=0,ch,nfd, tnfd=0, sw,
        snw=0, o, ot=0;
        
        double gst=14.5, tot=0, gtotal, Total;
        
        String str="", choice, choice1="Y";
        
        System.out.println("Welcome to the Multi Cuisine Restaurant");
        System.out.println("Starter Course: 1");
        System.out.println("Main Course : 2");
        System.out.println("Deserts: 3");
        System.out.println();
        
        while(choice1.equalsIgnoreCase("Y"))
        {
            System.out.println("Enter for Starter");
            System.out.println("Enter for Main Course");
            System.out.println("Enter for Deserts");
            System.out.println();
            System.out.println("Enter your Choice");
            ch=in.nextInt();
            
            switch(ch)
            {
                case 1:
                    System.out.println("Welcome to Starter Menu");
                    System.out.println("Enter 'VS' for Veg Starter and 'NVS' for Non Veg Starter");
                    str=in.next();
                    
                    if(str.equalsIgnoreCase("VS"))
                    {
                        System.out.println("Starters \t\t\t Price in Rupees");
                        System.out.println(" 1. Paneer Tikka \t\t\t 110");
                        System.out.println(" 2. Veg Seekh Kabab \t\t\t 110");
                        System.out.println(" 3. Hara Bhara Kabab \t\t\t 110");
                        System.out.println(" 4. Shanghai Spring Roll \t\t 150");
                        System.out.println(" 5. American Corn Roll \t\t\t 150");
                        System.out.println(" 6. Crispy American Corn \t\t 140");
                        System.out.println(" 7. Crispy Baby Corn \t\t\t 140");
                        System.out.println(" 8. Crispy Mushroom \t\t\t 120");
                        System.out.println(" 9. Crispy Chilly Potato \t\t 120");
                        System.out.println(" 10. Crispy Chilly Chana \t\t 120");
                        System.out.println();
                        
                        choice= "Y";
                        
                        while(choice.equalsIgnoreCase("Y"))
                        {
                            System.out.println("Choose the Veg Starter by entering no.");
                            vstr=in.nextInt();
                            
                            System.out.println("Enter the Quantity");
                            tvstr= in.nextInt();
                            
                            if(vstr>=1 && vstr<=3)
                                amt = tvstr*110;
                            
                            if(vstr==4 || vstr == 5)
                                amt= tvstr*150;
                                
                            if(vstr == 6 || vstr == 7)
                                amt = tvstr*140;
                                
                            if(vstr == 8 || vstr == 9 || vstr == 10)
                                amt = tvstr * 120;
                                
                            tamt = tamt + amt;
                            System.out.println("Do you want to place more order? Enter Yes/No");
                            choice = in.next();
                            
                            if(choice.equalsIgnoreCase("No"))
                            {
                                gtotal= (gst/100)*tamt;
                                tot= gtotal+ tamt;
                                
                                choice1 = "N";
                            }
                        }
                        
                    }
                    
                    else if(str.equalsIgnoreCase("NVS"))
                    {
                        System.out.println("Non-Veg Starters \t\t\t Price in Rupees");
                        System.out.println("1. Chicken Tikka \t\t\t 170");
                        System.out.println("2. Murg Reshmi Kabab \t\t\t 170");
                        System.out.println("3. Murg Chili Kabab \t\t\t 160");
                        System.out.println("4. Chicken Seekh Kabab \t\t\t 180");
                        System.out.println("5. Tangdi Kabab \t\t\t 180");
                        System.out.println("6. Murg Tandoori \t\t\t 190");
                        System.out.println("7. Fish Ajwani Tikka \t\t\t 190");
                        System.out.println("8. Chili Chicken \t\t\t 160");
                        System.out.println("9. Drums Of Heaven \t\t\t 180");
                        System.out.println("10. Shanghai Chicken \t\t\t 180");
                        
                        choice= "Y";
                        
                        while(choice.equalsIgnoreCase("Y"))
                        {
                            System.out.println("Choose The Non-Veg Starter by entering the number");
                            nvstr= in.nextInt();
                            
                            System.out.println("Enter the quantity");
                            tnvstr = in.nextInt();
                            
                            if(nvstr== 1 || nvstr== 2)
                                amt = tnvstr * 170;
                                
                            if( nvstr==3 || nvstr==8)
                                amt= tnvstr *160;
                                
                            if(nvstr == 4 || nvstr==5 || nvstr==9 ||nvstr== 10)
                                amt = tnvstr*180;
                                
                            if(nvstr == 6 || nvstr==7)
                                amt = tnvstr * 190;
                                
                            tamt = tamt+amt;
                            
                            System.out.println("Do you want to place more order? Enter Yes/No");
                            choice = in.next();
                            
                            if(choice.equalsIgnoreCase("No"))
                            {
                                gtotal= (gst/100)*tamt;
                                tot= gtotal+ tamt;
                            
                                choice1 = "N";
                            }
                        }
                    }
                    break;
                    
                    case 2:
                        System.out.println(" Main Course:Indian and Chinese Dishes");
                        System.out.println("Eneter 'V' for Indian Veg Dishes, 'NV' for Indian Non-Veg Dishes and 'C for Chinese Dishes");
                        
                        str = in.next();
                        
                        if(str.equalsIgnoreCase("V"))
                        {
                            System.out.println("Welcome to Indian Veg Dishes");
                            System.out.println("Indian Veg Dishes \t\t\t Price in Rupees");
                            System.out.println("1. Shahi Paneer \t\t\t 180");
                            System.out.println("2. Navratam karma \t\t\t 180");
                            System.out.println("3. Kadahi paneer \t\t\t 150");
                            System.out.println("4. Malai Kofta \t\t\t\t 140");
                            System.out.println("5. Kadahi Paneer \t\t\t 140");
                            System.out.println("6. Vegetable Pakeeza \t\t\t 140");
                            System.out.println("7. Shabnam Currey \t\t\t 150");
                            System.out.println("8. Makai Corn Palak \t\t\t 150");
                            System.out.println("9. Vegtable Potato \t\t\t 110");
                            System.out.println("10. Kashmiri Pulao \t\t\t 140");
                            System.out.println("11. Butter Naan \t\t\t 40");
                            System.out.println("12. Stuffed Kulcha \t\t\t 60");
                            
                            choice="Y";
                            
                            while(choice.equalsIgnoreCase("Y"))
                            {
                                System.out.println("Choose the Indian Veg Dishes by entering the number");
                                vfd= in.nextInt();
                                
                                System.out.println("Enter the quantity");
                                tvfd = in.nextInt();
                                
                                if(vfd == 1 || vfd == 2)
                                    amt= tvfd * 180;
                                    
                                if(vfd ==3 || vfd == 7 || vfd == 8)
                                    amt = tvfd * 150;
                                    
                                if(vfd == 4 || vfd == 5 || vfd == 6|| vfd ==10)
                                    amt = tvfd * 140;
                                    
                                if(vfd== 9)
                                    amt = tvfd * 110;
                                
                                if(vfd == 11)
                                    amt = tvfd * 40;
                                    
                                if(vfd == 12)
                                    amt = tvfd * 60;
                                
                                tamt = tamt+ amt;
                                
                                System.out.println("Do you want to place more order? Enter Yes/No");
                                choice = in.next();
                                
                                    if(choice.equalsIgnoreCase("No"))
                                {
                                gtotal= (gst/100)*tamt;
                                tot= gtotal+ tamt;
                                
                                choice1 = "N";
                                }
                            }
                        }
                        
                        else if(str.equalsIgnoreCase("NV"))
                        {
                            System.out.println("Welcome to Indian Non-Veg Starter");
                            System.out.println("Indian Non-Veg Dishes \t\t\t Price in Rupees");
                            System.out.println("1. Chicken Tikka Masala \t\t\t 180");
                            System.out.println("2. Chicken Tikka Labadar \t\t 180");
                            System.out.println("3. Chicken Bharta \t\t\t 150");
                            System.out.println("4. Kadahi Chicken \t\t\t 160");
                            System.out.println("5. Mughalai Chicken \t\t\t 160");
                            System.out.println("6. Murg Chicken Karma \t\t\t 160");
                            System.out.println("7. Chicken Do Pyaza \t\t\t 170");
                            System.out.println("8. Murg Marallam \t\t\t 170");
                            System.out.println("9. Mutton Rogam Josh \t\t\t 190");
                            System.out.println("10. Praven Malai Curry \t\t\t 190");
                            System.out.println("11. Fish Sarsowala \t\t\t 140");
                            System.out.println("12. Fish Dhaniawala \t\t\t 140");
                            
                            choice= "Y";
                            
                            while(choice.equalsIgnoreCase("Y"))
                            {
                               System.out.println("Choose the order by entering the number");
                               fd=in.nextInt();
                               
                               System.out.println("Enter the quantity");
                               tfd=in.nextInt();
                               
                               if(fd==1 || fd == 2)
                                   amt = tfd * 180;
                                   
                                if(fd == 3)
                                amt = tfd*150;
                                
                                if(fd== 4|| fd == 5|| fd == 6|| fd == 12)
                                    amt = tfd*160;
                                    
                                if(fd== 7||fd == 8)
                                     amt = tfd*170;
                                     
                                if(fd==9 || fd==10)
                                    amt=tfd*190;
                                    
                                if(fd==11 || fd== 12)
                                    amt = tfd*140;
                                    
                                tamt= tamt+amt;
                                
                                System.out.println("Do you want tp place more order, Enter Yes/No");
                                choice=in.next();
                                
                                if(choice.equalsIgnoreCase("No"))
                            {
                                gtotal= (gst/100)*tamt;
                                tot= gtotal+ tamt;
                                
                                choice1 = "N";
                            }
                            }
                        }
                        
                        else if(str.equalsIgnoreCase("C"))
                        {
                            System.out.println("Welcome to Chinese Dishes");
                            System.out.println("Chinese Dishes \t\t\t\t Price in Rupees");
                            System.out.println("1. Fried Rice \t\t\t\t 130");
                            System.out.println("2. Hakka Noodles \t\t\t 200");
                            System.out.println("3. Dumpling 6pcs \t\t\t 180");
                            System.out.println("4. Kung Pao Chicken \t\t\t 200");
                            System.out.println("5. Peking Duck \t\t\t\t 230");
                            System.out.println("5. Mapo Tofu \t\t\t\t 150");
                            System.out.println("6. Wonton Soup \t\t\t\t 100");
                            System.out.println("7. Jiaozi 6pcs \t\t\t\t 130");
                            System.out.println("8. Spring Rolls \t\t\t 130");
                            System.out.println("9. Gobi Manchurian \t\t\t 180");
                            System.out.println("10. Dim Sum \t\t\t\t 100");
                            
                            choice="Y";
                            
                            while(choice.equalsIgnoreCase("Y"))
                            {
                                System.out.println("Choose the order by entering the number");
                                nvfd = in.nextInt();
                                
                                System.out.println("Enter the quantity");
                                tnvfd = in.nextInt();
                                
                                if(nvfd==1 || nvfd==7|| nvfd==8)
                                    amt = tnvfd*130;
                                    
                                if(nvfd==2|| nvfd ==4)
                                    amt = tnvfd*200;
                                    
                                if(nvfd==3|| nvfd==9)
                                    amt= tnvfd*180;
                                    
                                if(nvfd==5)
                                    amt= tnvfd*230;
                                    
                                if(nvfd==6|| nvfd==10)
                                    amt= tnvfd*100;
                                
                                tamt= tamt+amt;
                                System.out.println("Do you want to place more order. Enter Yes/No");
                                choice=in.next();
                                
                                if(choice.equalsIgnoreCase("No"))
                            {
                                gtotal= (gst/100)*tamt;
                                tot= gtotal+ tamt;
                                choice1 = "N";
                            }
                            }
                        }
                        break;
                        
                        
                        case 3:
                            System.out.println("Welcome To Deserts");
                            System.out.println("Enter 'I' For Ice-Cream, enter 'S' for Sweets, enter 'O' For Others");
                            str = in.next();
                            
                            if(str.equalsIgnoreCase("I"))
                            {   System.out.println("Ice Cream \t\t\t\t Price in Rupees");
                                System.out.println("1.Vanilla Ice-cream \t\t\t 40");
                                System.out.println("2.Chocolate Ice-cream \t\t\t 50");
                                System.out.println("3.Mint Chocolate Chip Ice-cream \t 60");
                                System.out.println("4.Chocolate Chip Cookie Dough Ice-cream  60");
                                System.out.println("5.Butter Pecan Ice-Cream \t\t 50");
                                System.out.println("6.Oreo Ice-cream \t\t\t 60");
                                System.out.println("7.Pistachio Ice-cream \t\t\t 80");
                                System.out.println("8.Nolen-Gur Ice Cream \t\t\t 70");
                                System.out.println("9.Neapolitian Ice-cream \t\t 80");
                                System.out.println("10.Moose Tracks \t\t\t 60");
                                
                                choice="Y";
                                
                                while(choice.equalsIgnoreCase("Y"))
                                {
                                    System.out.println("Order food by Entering the no.");
                                    nfd=in.nextInt();
                                    
                                    System.out.println("Enter The Quantity");
                                    tnfd=in.nextInt();
                                    
                                    if(nfd==1)
                                        amt= tnfd*40;
                                    
                                    if(nfd == 2 || nfd==5)
                                        amt= tnfd*50;
                                    
                                    if(nfd ==3|| nfd==4 || nfd==6 || nfd==10)
                                        amt= tnfd*60;
                                        
                                    if(nfd==7 || nfd==9)
                                        amt= tnfd*80;
                                        
                                    if(nfd==8)
                                        amt= tnfd*70;
                                        
                                    tamt= tamt+ amt;
                                    
                                    System.out.println("Do you want to order more. Enter Yes/No");
                                    choice=in.next();
                                    if(choice.equalsIgnoreCase("No"))
                                    {
                                    gtotal= (gst/100)*tamt;
                                    tot= gtotal+ tamt;
                                    choice1 = "N";
                                    }
                                }
                            }
                            
                            else if(str.equalsIgnoreCase("S"))
                            {
                                System.out.println("Sweets \t\t\t\t Price in rupees");
                                System.out.println("1.Gulab Jamun \t\t\t\t 15");
                                System.out.println("2.Jalebi \t\t\t\t 20");
                                System.out.println("3.Laddu \t\t\t\t 20");
                                System.out.println("4.Kheer \t\t\t\t 30");
                                System.out.println("5.Barfi \t\t\t\t 15");
                                System.out.println("6.Rabri \t\t\t\t 30");
                                System.out.println("7.Gajar Ka Halwa \t\t\t 40");
                                System.out.println("8.Rasmalai \t\t\t\t 30");
                                System.out.println("9.Kalakand \t\t\t\t 20");
                                System.out.println("10.Tiramasu \t\t\t\t 50");
                                
                                choice="Y";
                                
                                while(choice.equalsIgnoreCase("Y"))
                                {
                                    System.out.println("Place Order By Entering the Food No.");
                                    sw=in.nextInt();
                                    
                                    System.out.println("Enter the Quantity");
                                    snw=in.nextInt();
                                    
                                    if(sw==1 || sw==5)
                                        amt= snw*15;
                                        
                                    if(sw==2 || sw==3 || sw==9)
                                        amt= snw*20;
                                        
                                    if(sw==4 || sw==6 || sw==8)
                                        amt= snw*30;
                                        
                                    if(sw==7)
                                        amt= snw*40;
                                        
                                    if(sw==10)
                                        amt= snw*50;
                                        
                                    tamt= tamt+amt;
                                    
                                    System.out.println("Do you want to place more order? Enter Yes/No");
                                    choice=in.next();
                                    
                                        if(choice.equalsIgnoreCase("No"))
                                    {
                                    gtotal= (gst/100)*tamt;
                                    tot= gtotal+ tamt;
                                    choice1 = "N";
                                    }   
                                }
                            }
                            
                            else if(str.equalsIgnoreCase("O"))
                            {   System.out.println("Others \t\t\t\t Price in Rupees");
                                System.out.println("1.Gelato \t\t\t\t 50");
                                System.out.println("2.Sorbet \t\t\t\t 30");
                                System.out.println("3.Frozen Yougurt \t\t\t 20");
                                System.out.println("4.Cinamon Basil \t\t\t 50");
                                System.out.println("5.Red Curry Pandan \t\t\t 40");
                                System.out.println("6.Sherbet \t\t\t\t 50");
                                
                                choice="Y";
                                
                                while(choice.equalsIgnoreCase("Y"))
                                {
                                    System.out.println("Place your order by entering the food no.");
                                    o=in.nextInt();
                                    
                                    System.out.println("Enter the quantity");
                                    ot=in.nextInt();
                                    
                                    if(o==1 || o==4 || o==6)
                                        amt= ot*50;
                                        
                                    if(o==2)
                                        amt= ot*30;
                                        
                                    if(o==3)
                                        amt= ot*20;
                                        
                                    if(o==5)
                                        amt= ot*40;
                                        
                                     tamt = tamt+amt;
                                     
                                    System.out.println("Do you want to place more order? Enter Yes/No");
                                    choice=in.next();
                                    
                                    if(choice.equalsIgnoreCase("No"))
                                    {
                                    gtotal= (gst/100)*tamt;
                                    tot= gtotal+ tamt;
                                    
                                    choice1 = "N";
                                    }
                                }
                            }
                            break;
                            
                            default:
                                System.out.println("You entered the wrong NUMBER");
                            break;                
            }
        }
        
          Total=tot;
          System.out.println("The Bill of the Order is ="+Total);
          System.out.println("The Gst rate on The food ="+gst+"%");
          System.out.println();
          System.out.println("THANK YOU FOR ORDERING FROM OUR RSTAURANT!!!!!");
          System.out.println("\t\t VISIT AGAIN!!!!");

          in.close();
    }
}