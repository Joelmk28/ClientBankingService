package com.jmk;

import com.jmk.proxy.BankAccountService;
import com.jmk.proxy.BankWS;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        BankAccountService proxyWs = new BankWS().getBankAccountServicePort();
        System.out.println( "Resulat de la conversion est  "+proxyWs.convertionFrancDollars(44000) );

    }
}
