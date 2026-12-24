package com.prismcrew.translate.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prismcrew.translate.MainActivity
import com.prismcrew.translate.ui.theme.PrismTranslateTheme

class CrashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val errorLog = intent.getStringExtra("ERROR_LOG") ?: "Bilinmeyen kritik hata."

        setContent {
            PrismTranslateTheme {
                val clipboardManager = LocalClipboardManager.current
                val pink = Color(0xFFFF2A85)
                val cyan = Color(0xFF00E5FF)

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF07090E))
                        .statusBarsPadding()
                        .navigationBarsPadding()
                        .padding(18.dp)
                ) {
                    Text(
                        text = "⚠️ PRISM CRASH REPORT",
                        color = pink,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.5.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Sistem beklenmeyen bir hatayla karşılaştı:",
                        color = Color(0xFF94A3B8),
                        fontSize = 12.sp
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF0F131D))
                            .border(1.dp, pink.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                            .padding(12.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(
                            text = errorLog,
                            color = Color(0xFFF8FAFC),
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            lineHeight = 16.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0xFF161B28))
                                .border(1.dp, cyan.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                                .clickable {
                                    clipboardManager.setText(AnnotatedString(errorLog))
                                    Toast.makeText(this@CrashActivity, "Hata logu kopyalandı", Toast.LENGTH_SHORT).show()
                                }
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Logu Kopyala", color = cyan, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(pink)
                                .clickable {
                                    startActivity(Intent(this@CrashActivity, MainActivity::class.java))
                                    finish()
                                }
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Yeniden Başlat", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}
