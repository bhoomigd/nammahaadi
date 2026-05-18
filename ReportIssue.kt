package com.nammahaadi.app.community

data class ReportIssue(
    val issueId: Int,
    val description: String,
    val location: String,
    val severity: String
)