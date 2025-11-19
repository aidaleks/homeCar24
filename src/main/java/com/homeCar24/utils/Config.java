package com.homeCar24.utils;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public final class Config {
	private static final Properties properties = new Properties();

	static {
		try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
			if (in != null) {
				properties.load(in);
			}
			// System properties override file values
			System.getProperties().forEach((k, v) -> properties.setProperty(String.valueOf(k), String.valueOf(v)));
		} catch (IOException e) {
			throw new RuntimeException("Failed to load config.properties", e);
		}
	}

	private Config() { }

	public static String getBaseUrl() {
		return properties.getProperty("baseUrl", "http://localhost:8080");
	}

	public static boolean isHeadless() {
		return Boolean.parseBoolean(properties.getProperty("headless", "false"));
	}

	public static boolean isWindowMaximize() {
		return Boolean.parseBoolean(properties.getProperty("windowMaximize", "true"));
	}

	public static Duration getImplicitWait() {
		return Duration.ofSeconds(Long.parseLong(properties.getProperty("implicitWaitSec", "5")));
	}

	public static Duration getPageLoadTimeout() {
		return Duration.ofSeconds(Long.parseLong(properties.getProperty("pageLoadTimeoutSec", "60")));
	}

	public static Duration getScriptTimeout() {
		return Duration.ofSeconds(Long.parseLong(properties.getProperty("scriptTimeoutSec", "30")));
	}

	public static boolean isAuthEnabled() {
		return Boolean.parseBoolean(properties.getProperty("authEnabled", "false"));
	}

	public static String getAuthUser() {
		return properties.getProperty("authUser", "");
	}

	public static String getAuthPassword() {
		return properties.getProperty("authPassword", "");
	}
}


