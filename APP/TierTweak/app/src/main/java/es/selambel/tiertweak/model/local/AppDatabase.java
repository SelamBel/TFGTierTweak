package es.selambel.tiertweak.model.local;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import es.selambel.tiertweak.model.local.dao.FieldDao;
import es.selambel.tiertweak.model.local.dao.TemplateDao;
import es.selambel.tiertweak.model.local.dao.TierDao;
import es.selambel.tiertweak.model.local.dao.TierValueDao;
import es.selambel.tiertweak.model.local.dao.UserDao;
import es.selambel.tiertweak.model.local.entities.FieldEntity;
import es.selambel.tiertweak.model.local.entities.TemplateEntity;
import es.selambel.tiertweak.model.local.entities.TierEntity;
import es.selambel.tiertweak.model.local.entities.TierValueEntity;
import es.selambel.tiertweak.model.local.entities.UserEntity;

@Database(
        entities = {
                UserEntity.class,
                TemplateEntity.class,
                FieldEntity.class,
                TierEntity.class,
                TierValueEntity.class
        },
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract UserDao userDao();
    public abstract TemplateDao templateDao();
    public abstract FieldDao fieldDao();
    public abstract TierDao tierDao();
    public abstract TierValueDao tierValueDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "tiertweak_db"
                    )
                    .allowMainThreadQueries() // Consistente con el estilo actual del proyecto
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}