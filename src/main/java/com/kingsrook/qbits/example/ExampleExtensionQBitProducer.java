/*
 * Copyright (c) 2022-2025 QRunIO, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.example;

import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.qbits.QBitMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.qbits.QBitProducer;


/*******************************************************************************
 ** Producer class for the Example Extension QBit.
 *******************************************************************************/
public class ExampleExtensionQBitProducer implements QBitProducer
{
   public static final String GROUP_ID    = "com.kingsrook.qbits";
   public static final String ARTIFACT_ID = "qbit-example-extension";
   public static final String VERSION     = loadVersion();

   /*******************************************************************************
    ** Keep the installed version consistent with the Maven project.
    *******************************************************************************/
   private static String loadVersion()
   {
      try(var input = ExampleExtensionQBitProducer.class.getResourceAsStream("/example-extension.properties"))
      {
         if(input == null)
         {
            throw new IllegalStateException("Missing example-extension.properties. Build the template with Maven.");
         }
         var properties = new java.util.Properties();
         properties.load(input);
         String version = properties.getProperty("version");
         if(version == null || version.isBlank() || version.contains("${"))
         {
            throw new IllegalStateException("Missing or unfiltered Maven version");
         }
         return (version);
      }
      catch(java.io.IOException e)
      {
         throw new IllegalStateException("Cannot read example-extension.properties", e);
      }
   }


   private ExampleExtensionQBitConfig config;



   /*******************************************************************************
    ** Produce this QBit into the given QInstance.
    *******************************************************************************/
   @Override
   public void produce(QInstance qInstance, String namespace) throws QException
   {
      if(config == null)
      {
         config = new ExampleExtensionQBitConfig();
      }
      var errors = new java.util.ArrayList<String>();
      config.validate(qInstance, errors);
      if(!errors.isEmpty())
      {
         throw new QException("Configuration errors: " + String.join(", ", errors));
      }

      QBitMetaData qBitMetaData = new QBitMetaData()
         .withGroupId(GROUP_ID)
         .withArtifactId(ARTIFACT_ID)
         .withVersion(VERSION)
         .withNamespace(namespace)
         .withConfig(config);

      qInstance.addQBit(qBitMetaData);

      if(config != null && config.getTargetTableName() != null)
      {
         applyTableCustomizations(qInstance, config.getTargetTableName());
      }
   }



   /*******************************************************************************
    ** Apply customizations to the target table.
    *******************************************************************************/
   private void applyTableCustomizations(QInstance qInstance, String tableName)
   {
      // Implement your extension logic here
   }



   /*******************************************************************************
    ** Fluent setter for config
    *******************************************************************************/
   public ExampleExtensionQBitProducer withConfig(ExampleExtensionQBitConfig config)
   {
      this.config = config;
      return this;
   }
}
