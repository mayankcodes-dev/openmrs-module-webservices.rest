/**
 * This Source Code Form is subject to the terms of the Mozilla Public License,
 * v. 2.0. If a copy of the MPL was not distributed with this file, You can
 * obtain one at http://mozilla.org/MPL/2.0/. OpenMRS is also distributed under
 * the terms of the Healthcare Disclaimer located at http://openmrs.org/license.
 *
 * Copyright (C) OpenMRS Inc. OpenMRS is a registered trademark and the OpenMRS
 * graphic logo is a trademark of OpenMRS Inc.
 */
package org.openmrs.module.webservices.rest.web.v1_0.resource.openmrs1_10;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openmrs.Drug;
import org.openmrs.DrugReferenceMap;
import org.openmrs.api.context.Context;
import org.openmrs.module.webservices.rest.web.RestTestConstants1_10;
import org.openmrs.module.webservices.rest.web.api.RestHelperService;
import org.openmrs.module.webservices.rest.web.resource.impl.BaseDelegatingResourceTest;

public class DrugReferenceMapResource1_10Test extends BaseDelegatingResourceTest<DrugReferenceMapResource1_10, DrugReferenceMap> {
	
	@BeforeEach
	public void before() throws Exception {
		executeDataSet(RestTestConstants1_10.DRUG_REFERENCE_MAP_TEST_DATASET);
	}
	
	@Override
	public DrugReferenceMap newObject() {
		return Context.getService(RestHelperService.class).getObjectByUuid(DrugReferenceMap.class,
		    RestTestConstants1_10.DRUG_REFERENCE_MAP_UUID);
	}
	
	@Override
	public String getDisplayProperty() {
		return "Panadol - concept_map_type";
	}
	
	@Override
	public String getUuidProperty() {
		return RestTestConstants1_10.DRUG_REFERENCE_MAP_UUID;
	}
	
	@Override
	public void validateDefaultRepresentation() throws Exception {
		super.validateDefaultRepresentation();
		assertPropPresent("display");
		assertPropPresent("uuid");
		assertPropPresent("drug");
		assertPropPresent("conceptReferenceTerm");
		assertPropPresent("conceptMapType");
		assertPropNotPresent("auditInfo");
	}
	
	@Override
	public void validateFullRepresentation() throws Exception {
		super.validateDefaultRepresentation();
		assertPropPresent("display");
		assertPropPresent("uuid");
		assertPropPresent("drug");
		assertPropPresent("conceptReferenceTerm");
		assertPropPresent("conceptMapType");
		assertPropPresent("auditInfo");
	}
	
	@Test
	public void isOwnedByParent_shouldReturnTrueOnlyForOwningDrug() {
		DrugReferenceMap map = getObject();
		Drug owningDrug = map.getDrug();
		Drug otherDrug = Context.getConceptService().getDrugByUuid("sece2323fa-0fa0-461f-9b59-6765997d849d");
		Assertions.assertNotNull(otherDrug);
		
		Assertions.assertTrue(getResource().isOwnedByParent(map, owningDrug));
		Assertions.assertFalse(getResource().isOwnedByParent(map, otherDrug));
		Assertions.assertFalse(getResource().isOwnedByParent(map, null));
		Assertions.assertFalse(getResource().isOwnedByParent(map, map));
	}
}
