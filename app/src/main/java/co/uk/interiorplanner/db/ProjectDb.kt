package co.uk.interiorplanner.db

import androidx.room.*
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import co.uk.interiorplanner.data.*

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val styleId: String,
    val suggestionJson: String
)

@Dao
interface ProjectDao {
    @Query("SELECT * FROM projects ORDER BY id DESC")
    suspend fun all(): List<ProjectEntity>

    @Insert
    suspend fun insert(p: ProjectEntity): Long

    @Delete
    suspend fun delete(p: ProjectEntity)
}

@Database(entities = [ProjectEntity::class], version = 1)
abstract class ProjectDb : RoomDatabase() {
    abstract fun dao(): ProjectDao
}

object ProjectMapper {
    fun toEntity(name: String, suggestion: DesignSuggestion) =
        ProjectEntity(
            name = name,
            styleId = suggestion.style.id,
            suggestionJson = Json.encodeToString(suggestion)
        )

    fun fromEntity(entity: ProjectEntity): DesignSuggestion =
        Json.decodeFromString(entity.suggestionJson)
}
