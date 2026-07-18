package test;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AdminSkillsPage;
import pages.LoginPage;

public class AdminSkillsTest extends BaseTest {

    @Test
    public void verifyAddSkill() throws InterruptedException {

        LoginPage lp = new LoginPage(driver);
        AdminSkillsPage admin = new AdminSkillsPage(driver);

        String uname = p.getProperty("username");
        String pwd = p.getProperty("password");

        lp.login(uname, pwd);

        Assert.assertTrue(lp.isDashboardDisplayed());

        String skillName = "Manual+Automation Testing";
        String description = "Above skill added Pooja Ingle";

        admin.addSkill(skillName, description);

        Assert.assertTrue(admin.isSkillAdded(skillName));

        Reporter.log("Skill Added Successfully", true);

        Thread.sleep(3000);
    }
}