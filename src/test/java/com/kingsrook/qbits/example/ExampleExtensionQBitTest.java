/*
 * Copyright (c) 2022-2025 QRunIO, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.example;


import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


/*******************************************************************************
 ** Exercise the example as a host application would.
 *******************************************************************************/
class ExampleExtensionQBitTest
{
   /*******************************************************************************
    ** Register the example and verify the version reported to the host.
    *******************************************************************************/
   @Test
   void registersWithHost() throws Exception
   {
      QInstance instance = new QInstance();
      instance.addTable(new com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData().withName("target"));
      var config = new ExampleExtensionQBitConfig().withTargetTableName("target");
      new ExampleExtensionQBitProducer().withConfig(config).produce(instance, "demo");
      assertThat(instance.getQBits()).hasSize(1);
      var identity = instance.getQBits().values().iterator().next();
      assertThat(identity.getVersion()).isNotBlank().isEqualTo(System.getProperty("qbit.artifactVersion"));
      assertThat(instance.getTable("target")).isNotNull();
   }


   /*******************************************************************************
    ** Invalid configuration must not leave a partially installed QBit.
    *******************************************************************************/
   @Test
   void rejectsInvalidConfiguration()
   {
      QInstance instance = new QInstance();
      var producer = new ExampleExtensionQBitProducer().withConfig(new ExampleExtensionQBitConfig().withTargetTableName("missing"));
      assertThatThrownBy(() -> producer.produce(instance, "demo")).isInstanceOf(QException.class);
      assertThat(instance.getQBits()).isEmpty();
   }
}
