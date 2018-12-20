package org.justing.commons.util;

import org.justing.commons.exception.GenericException;

/**
 * 异常工具类
 * @author liuzhsh
 */
public class ExceptionUtil {

    /**
     * 将Exception和Error转换为RuntimeException
     */
	public static RuntimeException unchecked(Throwable t) {

		if (t instanceof RuntimeException) {
			throw (RuntimeException) t;
		}
		if (t instanceof Error) {
			throw (Error) t;
		}
		throw new GenericException(t);
	}
	
}
