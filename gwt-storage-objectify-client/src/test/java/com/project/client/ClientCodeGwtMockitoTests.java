package com.project.client;

import static org.junit.Assert.assertEquals;

import java.util.Date;

import org.junit.Test;
import org.junit.runner.RunWith;

import com.google.gwt.i18n.shared.DateTimeFormat;
import com.google.gwt.user.client.ui.Label;
import com.google.gwtmockito.GwtMockitoTestRunner;

@RunWith(GwtMockitoTestRunner.class)
public class ClientCodeGwtMockitoTests {

  @Test
  public void dateTimeFormat() {
    assertEquals("2021", DateTimeFormat.getFormat(DateTimeFormat.PredefinedFormat.YEAR).format(new Date(1639071040914L)));
  }

  /**
   * GwtMockitoTestRunner does not really load/interpret the DOM but it does allow to use client code in test (vs GWTTestCase see {@link ClientCodeGwtTests#testLabel()})
   */
  @Test
  public void label() {
    assertEquals("", new Label("hello").getText());
  }

}
