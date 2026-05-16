package com.capgemini.ip.mavuno.daotest;

import java.util.ArrayList;
import java.util.List;

import junit.framework.Assert;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO;

@Ignore
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"/daoBeans.xml"})
public class BatchDAOImplTest {

    @Autowired
    BatchDAO batchDao;

    @BeforeClass
    public static void setUpBeforeClass() throws Exception {}

    @Before
    public void setUp() throws Exception {}

    @Test
    public void deleteBatchEntryTest() {


        final List<String> batchList = new ArrayList<String>();

        batchList.add("MAHENDEVFUN20140820164242907");
        batchList.add("MAHENDEVFUN20140820164535255");

        boolean deletedSuccessfully = false;

        deletedSuccessfully = batchDao.deleteBatchEntry(batchList);
        Assert.assertEquals(deletedSuccessfully, true);

    }
}
