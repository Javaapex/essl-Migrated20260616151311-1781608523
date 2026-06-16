**Test Plan for Migrated Java Project**

**Unit Test Inventory**

1. `ProjectApplication`:
	* `main` method: assert that application starts successfully
2. `AttendanceController`:
	* `buildSummary` method: assert that summary string is correctly formatted
	* `sendAttendanceEmailHtml` method: assert that email is sent successfully
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert that email is sent successfully

**Automated Test Plan**

1. Integration tests:
	* Test SOAP client connectivity
	* Test attendance service functionality
	* Test email service functionality
2. API checks:
	* Test attendance API endpoints (e.g. GET /api/attendance, POST /api/attendance)
3. Regression suite:
	* Test attendance report generation
	* Test weekly attendance report generation
	* Test daily attendance email generation

**Manual Test Cases**

1. User flow: Attendance report generation
	* Steps:
		1. Log in to application
		2. Navigate to attendance report page
		3. Select date range
		4. Click "Generate Report"
	* Expected result: Attendance report is generated and displayed correctly
2. User flow: Weekly attendance report generation
	* Steps:
		1. Log in to application
		2. Navigate to weekly attendance report page
		3. Select date range
		4. Click "Generate Report"
	* Expected result: Weekly attendance report is generated and displayed correctly
3. User flow: Daily attendance email generation
	* Steps:
		1. Log in to application
		2. Navigate to daily attendance email page
		3. Select date range
		4. Click "Send Email"
	* Expected result: Daily attendance email is sent successfully

**Version-Migration Focus**

1. Dependency version changes:
	* Test that application still compiles and runs with updated dependencies
	* Test that application still functions correctly with updated dependencies
2. Runtime version changes:
	* Test that application still runs correctly on updated runtime environment
	* Test that application still functions correctly on updated runtime environment
3. SOAP client changes:
	* Test that SOAP client still connects to SOAP server correctly
	* Test that SOAP client still sends and receives data correctly
4. Email service changes:
	* Test that email service still sends emails correctly
	* Test that email service still handles email exceptions correctly