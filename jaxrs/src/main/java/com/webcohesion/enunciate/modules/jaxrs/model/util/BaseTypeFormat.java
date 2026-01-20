package com.webcohesion.enunciate.modules.jaxrs.model.util;

import com.webcohesion.enunciate.javac.decorations.TypeMirrorDecorator;
import com.webcohesion.enunciate.javac.decorations.type.TypeMirrorUtils;

import javax.lang.model.type.TypeMirror;
import java.util.Map;

public class BaseTypeFormat {

  public static String inferFrom(MediaType mediaType, TypeMirror returnType) {
    if (mediaType.getMediaType().equals("application/octet-stream")) {
      return "binary";
    }
    return null;
  }
}
