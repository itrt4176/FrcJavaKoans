package engine;

import static engine.text.Localizable.local;

import engine.text.Localizable;

public class Texts {

    // Sensei

    public static final Localizable<String> MOUNTAINS_ARE_AGAIN_MERELY_MOUNTAINS =
        local("Mountains are again merely mountains.");
    public static final Localizable<String> THINKING =
        local("Thinking %s ...");
    public static final Localizable<String> HAS_DAMAGED_YOUR_KARMA =
        local("%s has damaged your karma.");
    public static final Localizable<String> THE_MASTER_SAYS =
        local("The master says:");
    public static final Localizable<String> THE_ANSWERS_YOU_SEEK =
        local("The answers you seek...");
    public static final Localizable<String> YOU_HAVE_NOT_REACHED_ENLIGHTMENT =
        local("  You have not yet reached enlightment ...");
    public static final Localizable<String> EXPECTED_METHOD_TO_BE_PUBLIC =
        local("Expected  method %s to be public, but found it not public.");
    public static final Localizable<String> THE_METHOD_APPEARS_TO_PRODUCE_AN_ERROR =
        local("The method %s appears to produce an error: %s.");
    public static final Localizable<String> THE_METHOD_APPEARS_TO_DIVIDE_BY_0 =
        local("The method %s appears to divide a number by 0 (which is not allowed).");
    public static final Localizable<String> THE_CODE_TRIED_BY_THE_SENSEI_SEEMS_TO_NOT_FINISH =
        local("The following code, tried by the Sensi, appears to not finish. Did you code an infinite loop?");
    public static final Localizable<String> THE_METHOD_SEEMS_TO_RECURSE_INFINITELY =
        local("The method %s appears to not finish. Did you call the method in itself, forming an infinite loop?");
    public static final Localizable<String> THE_CONSTRUCTOR_APPEARS_TO_PRODUCE_AN_ERROR =
        local("The constructor of %s appears to produce an error: %s.");
    public static final Localizable<String> EXPECTED_TO_FIND_MEHOD_NO_PARAMS =
        local("Expected to find a public method without parameters called '%s' in src/main/java/%s.java but did not find any.");
    public static final Localizable<String> EXPECTED_METHOD_TO_BE_STATIC =
        local("Expected method '%s' in src/main/java/%s.java to have the 'static' modifier, but it had not.");
    public static final Localizable<String> EXPECTED_METHOD_TO_NOT_BE_STATIC =
        local("Expected method '%s' in src/main/java/%s.java to not have the 'static' modifier, but it had.");
    public static final Localizable<String> EXPECTED_TO_FIND_MEHOD_RETURN_TYPE =
        local("Expected to find a method called '%s' in src/main/java/%s.java with a '%s' return type but did not find any.");
    public static final Localizable<String> EXPECTED_TO_FIND_MEHOD_ONE_PARAM =
        local("Expected to find a public method called '%s' in src/main/java/%s.java with a %s parameter but did not find any.");
    public static final Localizable<String> EXPECTED_TO_FIND_MEHOD_MANY_PARAMS =
        local("Expected to find a public method called '%s' in src/main/java/%s.java with parameters of type %s but did not find any.");
    public static final Localizable<String> EXPECTED_CONSTRUCTOR_TO_BE_PUBLIC =
        local("Expected constructor in %s to be public but it is not.");
    public static final Localizable<String> EXPECTED_TO_FIND_CONSTRUCTOR_NO_PARAMS =
        local("Expected to find a public constructor without parameters in %s but did not find any.");
    public static final Localizable<String> EXPECTED_TO_FIND_CONSTRUCTOR_ONE_PARAM =
        local("Expected to find a public constructor in %s with a '%s' parameter but did not find any.");
    public static final Localizable<String> EXPECTED_TO_FIND_CONSTRUCTOR_MANY_PARAMS =
        local("Expected to find a public constructor in %s with parameters of type %s but did not find any.");
    public static final Localizable<String> EXPECTED_TO_FIND_A_CLASS_IN_THE_PACKAGE =
        local("Expected to find a class %s in the %s package, but did not find any.");
    public static final Localizable<String> EXPECTED_CLASS_TO_BE_INSTANTIABLE =
        local("Expected class %s to be instantiable, but it is not.");
    public static final Localizable<String> PLEASE_MEDITATE_ON =
        local("Please meditate on %s in src/main/java/koans/english/%s.java");
    public static final Localizable<String> THE_MASTER_SENSED_AN_HARMONY_BREACH_WHEN_ANSWERING =
        local("The master sensed the harmony dissolving when planning to answer %s.");
    public static final Localizable<String> THE_MASTER_SENSED_AN_HARMONY_BREACH_WHEN_LOOKING_AT =
        local("The master sensed the harmony dissolving when looking at the result of %s");
    public static final Localizable<String> THE_MASTER_SENSED_AN_HARMONY_BREACH_WHEN =
        local("The master sensed the harmony dissolving when:");
    public static final Localizable<String> WHEN_ANSWERING =
        local("  - planning to answer %s");
    public static final Localizable<String> WHEN_LOOKING_THE_RESULT_OF =
        local("  - and looking at the result of %s");
    public static final Localizable<String> WHEN_EXECUTING =
        local("  - executing:");
    public static final Localizable<String> AND_FINALLY_LOOKING_THE_RESULT_OF =
        local("  - and finally looking at the result of %s");
    public static final Localizable<String> CONSOLE =
        local("Console:");
    public static final Localizable<String> YOUR_PROGRESS_THUS_FAR =
        local("Your progress thus far: [%s%s%s] %s");
    public static final Localizable<String> AND =
        local(" and %s");
    public static final Localizable<String> EXPECTED_TO_FIND_FIELD_IN_CLASS =
        local("Expected to find a '%s' field in class %s, but did not find any.");
    public static final Localizable<String> BUG_FOUND =
        local("Oops, it seems there is a design issue in this Koan. Please transmit the following message to maintainers: '%s'.");

    // Assertions
    
    public static final Localizable<String> EXPECTED_TO_SEE_EMPTY_LINE_IN_CONSOLE_BUT_SAW_NOTHING =
        local("Expected to see an empty line in the console, but saw nothing!");
    public static final Localizable<String> EXPECTED_TO_SEE_EMPTY_LINE_IN_CONSOLE_BUT_SAW_INSTEAD =
        local("Expected to see an empty line in the console, but saw '%s' instead!");
    public static final Localizable<String> OK_DISPLAYED_EMPTY_LINE_IN_CONSOLE =
        local("Ok: displayed an empty line in the console.");
    public static final Localizable<String> EXPECTED_TO_SEE_IN_CONSOLE_BUT_SAW_NOTHING =
        local("Expected to see '%s' in the console when calling %s, but did not see it!");
    public static final Localizable<String> EXPECTED_TO_SEE_IN_CONSOLE_BUT_SAW_INSTEAD =
        local("Expected to see '%s' in the console when calling %s, but saw '%s' instead!");
    public static final Localizable<String> OK_DISPLAYED_IN_CONSOLE =
        local("Ok: displayed '%s' in the console when calling %s.");
    public static final Localizable<String> EXPECTED_TO_SEE_NOTHING_IN_CONSOLE_BUT_SAW_INSTEAD =
        local("Expected to not see anything more in the console when calling %s, but saw '%s' instead!");
    public static final Localizable<String> OK_ASKED_FOR_LINE_IN_CONSOLE =
        local("Ok: asked for a line in the console.");
    public static final Localizable<String> EXPECTED_FOR_USER_TO_ANSWER_IN_CONSOLE =
        local("Expected the user to be able to answer in the console, but they were not!");
    public static final Localizable<String> EXPECTED_VARIABLE_TO_EQUAL_BUT_IS_NULL =
        local("Expected %s to result in %s to be equal to %s but was null instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_BUT_RETURNED_NULL =
        local("Expected %s to return %s but returned null instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_BUT_RETURNED_NAN =
        local("Expected %s to return %s but returned 'Not A Number' instead. Did you divide 0 by 0?");
    public static final Localizable<String> EXPECTED_TO_RETURN_BUT_RETURNED_OTHER_TYPE =
        local("Expected %s to return a %s but returned a %s instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_IMPLEMENTING_BUT_RETURNED_NULL =
        local("Expected %s to return a %s but returned null instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_IMPLEMENTING_BUT_NOT =
        local("Expected %s to return an object implementing %s but %s is not!");
    public static final Localizable<String> EXPECTED_TO_RETURN_ANONYMOUS_BUT_RETURNED_NULL =
        local("Expected %s to return an anonymous implementation but returned null instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_ANONYMOUS_BUT_RETURNED =
        local("Expected %s to return an anonymous implementation but returned a %s instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_ANONYMOUS_BUT_RETURNED_LAMBDA =
        local("Expected %s to return an anonymous implementation but returned a lambda method instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_LAMBDA_BUT_RETURNED_NULL =
        local("Expected %s to return a lambda method but returned null instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_LAMBDA_BUT_RETURNED =
        local("Expected %s to return a lambda method but returned a %s instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_LAMBDA_BUT_RETURNED_ANONYMOUS =
        local("Expected %s to return a lambda method but returned an anonymous implementation instead!");
    public static final Localizable<String> EXPECTED_VARIABLE_TO_BE_BUT_WAS_OTHER_TYPE =
        local("Expected %s to result in %s being a %s but was a %s instead!");
    public static final Localizable<String> EXPECTED_VARIABLE_TO_EQUAL_BUT_EQUAL =
        local("Expected %s to result in %s being equal to %s but was equal to %s instead!");
    public static final Localizable<String> EXPECTED_TO_RETURN_BUT_RETURNED =
        local("Expected %s to return %s but returned %s instead!");
    public static final Localizable<String> OK_VARIABLE_EQUAL =
        local("Ok: %s is equal to %s.");
    public static final Localizable<String> OK_RETURNED =
        local("Ok: %s returned %s.");
    public static final Localizable<String> OK_RETURNED_OBJECT_IMPLEMENTS =
        local("Ok: return of %s implements %s.");
    public static final Localizable<String> OK_RETURNED_OBJECT_IS_ANONYMOUS =
        local("Ok: return of %s is an anonymous implementation.");
    public static final Localizable<String> OK_RETURNED_OBJECT_IS_LAMBDA =
        local("Ok: return of %s is a lambda method.");
    public static final Localizable<String> EXPECTED_TO_RETURN_INT_FROM_RANDOM_BUT_RETURNED =
        local("Expected %s to return %s from random number %s but returned %s instead!");
    public static final Localizable<String> OK_RETURNED_INT_FROM_RANDOM =
        local("Ok: %s returned %s from random number %s.");
    public static final Localizable<String> EXPECTED_TO_RETURN_INT_FROM_RANDOMS_BUT_RETURNED =
        local("Expected %s to return %s from random numbers %s but returned %s instead!");
    public static final Localizable<String> OK_RETURNED_INT_FROM_RANDOMS =
        local("Ok: %s returned %s from random numbers %s.");        
    public static final Localizable<String> EXPECTED_FIELD_TO_BE_PRIVATE =
        local("Expected '%s' field in class %s to be private, but it is not.");
    public static final Localizable<String> EXPECTED_FIELD_TO_BE_FINAL =
        local("Expected '%s' field in class %s to be final, but it is not.");
    public static final Localizable<String> EXPECTED_FIELD_TO_NOT_BE_FINAL =
        local("Expected '%s' field in class %s to not be final, but it is.");
    public static final Localizable<String> EXPECTED_FIELD_TO_BE_OF_TYPE =
        local("Expected '%s' field in class %s to be a '%s', but it is a '%s'.");
    public static final Localizable<String> EXPECTED_CLASS_TO_IMPLEMENT =
        local("Expected class %s to implement %s, but it does not.");

}
