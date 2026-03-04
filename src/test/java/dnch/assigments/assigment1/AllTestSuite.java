package dnch.assigments.assigment1;


import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        BankAccountTest.class,
        BankTest.class,
        BankAccountParameterizedTest.class
})
public class AllTestSuite {
}