package vn.khiconhimalaya.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF276749)
private val Leaf = Color(0xFF4F9D69)
private val Pale = Color(0xFFEAF4EC)
private val Ink = Color(0xFF20332A)

data class Exercise(
    val id: Int,
    val title: String,
    val category: String,
    val duration: String,
    val level: String,
    val description: String,
    val isFree: Boolean
)

private val exercises = listOf(
    Exercise(1, "Làm quen Khí Công Himalaya", "Cơ bản", "12 phút", "Mới bắt đầu",
        "Buổi làm quen với nhịp tập, tư thế và cách thực hành an toàn. Tập chậm, thoải mái và không cố gắng quá sức.", true),
    Exercise(2, "Khởi động toàn thân", "Cơ bản", "8 phút", "Mọi cấp độ",
        "Chuỗi vận động nhẹ giúp chuẩn bị cơ thể trước buổi tập chính.", true),
    Exercise(3, "Vạn Bộ Trường Sinh", "Vạn Bộ", "20 phút", "Cơ bản",
        "Video hướng dẫn thực hành Vạn Bộ Trường Sinh. Làm theo hướng dẫn của huấn luyện viên và điều chỉnh theo khả năng.", true),
    Exercise(4, "Ngũ hành động công – Bài 1", "Ngũ hành", "15 phút", "Cơ bản",
        "Giới thiệu bài tập thuộc nhóm Ngũ hành động công. Xem kỹ hướng dẫn trước khi thực hành.", true),
    Exercise(5, "Ngũ hành động công – Bài 2", "Ngũ hành", "18 phút", "Trung cấp",
        "Nội dung mẫu cho thư viện Ngũ hành. Video chính thức sẽ được quản trị viên cập nhật.", false),
    Exercise(6, "Thực hành tổng hợp", "Cơ bản", "25 phút", "Cơ bản",
        "Một buổi thực hành tổng hợp. Có thể chia nhỏ thời lượng và nghỉ khi cần.", false)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = lightColorScheme(
            primary = Forest, secondary = Leaf, background = Color(0xFFF7FAF7),
            surface = Color.White, onPrimary = Color.White, onBackground = Ink
        )) { AppRoot() } }
    }
}

@Composable
fun AppRoot() {
    var selectedTab by remember { mutableStateOf(0) }
    var selectedExercise by remember { mutableStateOf<Exercise?>(null) }
    var completed by remember { mutableStateOf(setOf<Int>()) }
    var category by remember { mutableStateOf("Tất cả") }

    if (selectedExercise != null) {
        ExerciseDetail(
            exercise = selectedExercise!!,
            done = completed.contains(selectedExercise!!.id),
            onBack = { selectedExercise = null },
            onComplete = {
                completed = if (completed.contains(selectedExercise!!.id))
                    completed - selectedExercise!!.id else completed + selectedExercise!!.id
            }
        )
        return
    }

    Scaffold(
        containerColor = Color(0xFFF7FAF7),
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                val tabs = listOf("Trang chủ", "Bài tập", "Tiến độ", "Cá nhân")
                val icons = listOf(Icons.Default.Home, Icons.Default.PlayCircle, Icons.Default.Insights, Icons.Default.Person)
                tabs.forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(icons[index], contentDescription = label) },
                        label = { Text(label, fontSize = 11.sp) }
                    )
                }
            }
        }
    ) { padding ->
        when (selectedTab) {
            0 -> HomeScreen(Modifier.padding(padding), completed.size,
                onStart = { selectedExercise = exercises.first() },
                onLibrary = { selectedTab = 1 })
            1 -> LibraryScreen(Modifier.padding(padding), category, { category = it },
                onSelect = { selectedExercise = it })
            2 -> ProgressScreen(Modifier.padding(padding), completed)
            else -> ProfileScreen(Modifier.padding(padding))
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier, completedCount: Int, onStart: () -> Unit, onLibrary: () -> Unit) {
    LazyColumn(modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(44.dp).background(Pale, CircleShape), contentAlignment = Alignment.Center) {
                    Text("KH", color = Forest, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(10.dp))
                Column {
                    Text("KHÍ CÔNG HIMALAYA", color = Forest, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("Chủ động sức khỏe – An vui cuộc sống", color = Color.Gray, fontSize = 11.sp)
                }
            }
        }
        item {
            Text("Xin chào!", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text("Sẵn sàng dành thời gian chăm sóc bản thân hôm nay?", color = Color.Gray)
        }
        item {
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Forest)) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("BÀI TẬP GỢI Ý", color = Color(0xFFD6F5DF), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text("Làm quen Khí Công Himalaya", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Text("12 phút  •  Mới bắt đầu", color = Color.White.copy(alpha = .85f))
                    Button(onClick = onStart, colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Forest)) {
                        Text("Bắt đầu tập")
                        Spacer(Modifier.width(6.dp))
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                    }
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Đã hoàn thành", "$completedCount bài", Modifier.weight(1f))
                StatCard("Mục tiêu", "Tập đều đặn", Modifier.weight(1f))
            }
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Khám phá bài tập", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("Xem tất cả", color = Forest, modifier = Modifier.clickable { onLibrary() })
            }
        }
        items(exercises.take(3)) { ex -> ExerciseRow(ex, false) { onStart() } }
        item {
            Text("Lưu ý: Tập trong giới hạn thoải mái; dừng lại nếu thấy đau, chóng mặt hoặc khó thở bất thường.",
                color = Color.Gray, fontSize = 12.sp)
        }
    }
}

@Composable
fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(14.dp)) {
            Text(title, color = Color.Gray, fontSize = 12.sp)
            Text(value, color = Forest, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        }
    }
}

@Composable
fun LibraryScreen(modifier: Modifier, category: String, onCategory: (String) -> Unit, onSelect: (Exercise) -> Unit) {
    val categories = listOf("Tất cả", "Cơ bản", "Vạn Bộ", "Ngũ hành")
    val filtered = if (category == "Tất cả") exercises else exercises.filter { it.category == category }
    Column(modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        Text("Thư viện bài tập", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Ink, modifier = Modifier.padding(top = 20.dp, bottom = 14.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.forEach { item ->
                FilterChip(selected = category == item, onClick = { onCategory(item) }, label = { Text(item) })
            }
        }
        LazyColumn(contentPadding = PaddingValues(vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(filtered) { ex -> ExerciseRow(ex, true) { onSelect(ex) } }
        }
    }
}

@Composable
fun ExerciseRow(ex: Exercise, showAccess: Boolean, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable { onClick() }, shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(58.dp).background(Pale, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.SelfImprovement, contentDescription = null, tint = Forest, modifier = Modifier.size(30.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(ex.title, fontWeight = FontWeight.SemiBold, color = Ink)
                Text("${ex.category} • ${ex.duration} • ${ex.level}", color = Color.Gray, fontSize = 11.sp)
            }
            if (showAccess && !ex.isFree) Text("Nâng cao", color = Forest, fontSize = 10.sp)
            else Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Forest)
        }
    }
}

@Composable
fun ExerciseDetail(exercise: Exercise, done: Boolean, onBack: () -> Unit, onComplete: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Color(0xFFF7FAF7))) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Quay lại") }
            Text("Chi tiết bài tập", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
        Box(Modifier.fillMaxWidth().height(220.dp).padding(horizontal = 16.dp)
            .background(Forest, RoundedCornerShape(20.dp)), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.PlayCircle, contentDescription = null, tint = Color.White, modifier = Modifier.size(64.dp))
                Text("Khu vực phát video", color = Color.White, fontWeight = FontWeight.SemiBold)
                Text("Sẽ kết nối video hiện có ở bước tích hợp nội dung", color = Color.White.copy(alpha = .8f), fontSize = 11.sp)
            }
        }
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(exercise.title, fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text("${exercise.category}  •  ${exercise.duration}  •  ${exercise.level}", color = Forest)
            Text("Hướng dẫn thực hành", fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Text(exercise.description, color = Color.DarkGray, lineHeight = 22.sp)
            Text("Lưu ý an toàn", fontWeight = FontWeight.Bold)
            Text("Thực hiện nhẹ nhàng, không nín thở hoặc cố vượt quá khả năng. Nếu xuất hiện đau, chóng mặt, khó thở bất thường, hãy dừng tập.", color = Color.Gray, fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
            Button(onClick = onComplete, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = if (done) Leaf else Forest)) {
                Icon(if (done) Icons.Default.CheckCircle else Icons.Default.Check, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(if (done) "Đã hoàn thành – bỏ đánh dấu" else "Đánh dấu đã hoàn thành")
            }
        }
    }
}

@Composable
fun ProgressScreen(modifier: Modifier, completed: Set<Int>) {
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Tiến độ luyện tập", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Ink)
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(18.dp)) {
                Text("Bài tập đã hoàn thành", color = Color.Gray)
                Text("${completed.size}", color = Forest, fontSize = 38.sp, fontWeight = FontWeight.Bold)
                Text("Các bài được đánh dấu hoàn thành trên thiết bị này.", color = Color.Gray, fontSize = 12.sp)
            }
        }
        Text("Lịch sử", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        if (completed.isEmpty()) Text("Bạn chưa đánh dấu bài tập nào. Hãy bắt đầu với một bài cơ bản nhé!", color = Color.Gray)
        else completed.forEach { id ->
            exercises.find { it.id == id }?.let { ExerciseRow(it, false) {} }
        }
        Text("Phiên bản thử nghiệm lưu tiến độ tạm thời trên thiết bị. Bản chính thức sẽ đồng bộ tài khoản.", color = Color.Gray, fontSize = 12.sp)
    }
}

@Composable
fun ProfileScreen(modifier: Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Tài khoản của tôi", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Ink)
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
            Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(54.dp).background(Pale, CircleShape), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = Forest, modifier = Modifier.size(30.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Học viên Khí Công", fontWeight = FontWeight.Bold)
                    Text("Tài khoản trải nghiệm", color = Color.Gray, fontSize = 12.sp)
                }
            }
        }
        listOf("Thông tin cá nhân", "Nhắc lịch tập", "Điều khoản sử dụng", "Chính sách quyền riêng tư", "Trợ giúp").forEach {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(it, modifier = Modifier.weight(1f))
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Forest)
                }
            }
        }
        Text("MVP 0.1.0 • Nội dung mẫu để kiểm thử giao diện", color = Color.Gray, fontSize = 11.sp)
    }
}
