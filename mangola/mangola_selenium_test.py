from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.edge.service import Service
from webdriver_manager.microsoft import EdgeChromiumDriverManager
import time

# Launch Microsoft Edge
driver = webdriver.Edge(service=Service(EdgeChromiumDriverManager().install()))
driver.maximize_window()

try:
    driver.get("http://localhost/mangola/")
    time.sleep(2)

    # Example test: click Login
    driver.find_element(By.LINK_TEXT, "Login").click()
    time.sleep(1)

    driver.find_element(By.NAME, "email").send_keys("testuser@example.com")
    driver.find_element(By.NAME, "password").send_keys("Test@123")
    driver.find_element(By.NAME, "submit").click()
    time.sleep(2)

    if "Welcome" in driver.page_source:
        print("✅ Login successful in Edge")
    else:
        print("❌ Login failed in Edge")

finally:
    driver.quit()
