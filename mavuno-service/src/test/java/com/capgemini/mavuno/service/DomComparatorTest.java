package com.capgemini.mavuno.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.dom.DomComparator;

public class DomComparatorTest {

	private Map<String, Element> referenceMap;
	
	private Map<String, Element> comparisionMap;
	
	private Map<String, String> matchedEleMap;
	
	private List<String> staticDOMList;
	
	private DomComparator domComparator;
	
	@Before
	public void setUp() throws Exception {

		domComparator = new DomComparator();
		
		// Reference 
		Element ref1 = new Element();	
		
		Map<String, String> refattr = new HashMap<String, String>();
		
		refattr.put("size", "10");
		
		ref1.setAttributes(refattr);
				
		referenceMap = new HashMap<String, Element>();
		
		referenceMap.put("path1", ref1);
		
		
		// Target
		Element com1 = new Element();	
		
		Map<String, String> comattr = new HashMap<String, String>();
		
		comattr.put("size", "10");

		com1.setAttributes(comattr);
				
		comparisionMap = new HashMap<String, Element>();
		
		comparisionMap.put("path1", com1);
		
		
		// Static DOM list
		staticDOMList = new ArrayList<String>();
		
		staticDOMList.add("path1");
		
		
		// Matched element
		matchedEleMap = new HashMap<String, String>();
		
		matchedEleMap.put("path1", "path1");
		
	}

	@After
	public void tearDown() throws Exception {
		
	}

	@Test
	public void testMatchDomsAllMatch() throws Exception {
		
		Assert.assertEquals(domComparator.matchDoms(referenceMap, comparisionMap, staticDOMList), matchedEleMap);
	}
	
	@Test
	public void testMatchDomsSomeMatch() throws Exception {
		
		Element com2 = new Element();
		
		Map<String, String> comattr1 = new HashMap<String, String>();
		
		comattr1.put("size", "12");
		
		com2.setAttributes(comattr1);
		
		comparisionMap.put("path2", com2);
	
		Assert.assertEquals(domComparator.matchDoms(referenceMap, comparisionMap, staticDOMList), matchedEleMap);
	}
}
