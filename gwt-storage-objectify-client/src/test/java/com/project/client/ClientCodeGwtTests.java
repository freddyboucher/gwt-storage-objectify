package com.project.client;

import java.util.Date;

import com.google.gwt.i18n.shared.DateTimeFormat;
import com.google.gwt.junit.client.GWTTestCase;
import com.google.gwt.user.client.ui.Label;

public class ClientCodeGwtTests extends GWTTestCase {

  @Override
  public String getModuleName() {
    return "com.project.AppJUnit";
  }

  public void testDateTimeFormat() {
    assertEquals("2021", DateTimeFormat.getFormat(DateTimeFormat.PredefinedFormat.YEAR).format(new Date(1639071040914L)));
  }

  /**
   * GWTTestCase does really load/interpret the DOM (vs GwtMockito see {@link ClientCodeGwtMockitoTests#label()})
   */
  public void testLabel() {
    assertEquals("hello", new Label("hello").getText());
  }
}
