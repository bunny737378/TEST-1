package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.data.worker.DriveBackupWorker;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ej4 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ DriveBackupWorker t;

    public /* synthetic */ ej4(DriveBackupWorker driveBackupWorker, byte b) {
        this.q = b;
        this.t = driveBackupWorker;
    }

    @Override // defpackage.et5
    public final Object b() {
        Intent launchIntentForPackage;
        byte b = this.q;
        woi woiVar = woi.a;
        DriveBackupWorker driveBackupWorker = this.t;
        switch (b) {
            case 0:
                ef8 ef8Var = DriveBackupWorker.j;
                ae0.g(driveBackupWorker.a);
                break;
            default:
                Context context = driveBackupWorker.a;
                oha ohaVar = new oha(context);
                if (ohaVar.b.areNotificationsEnabled() && (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName())) != null) {
                    PendingIntent activity = PendingIntent.getActivity(context, 0, launchIntentForPackage, 201326592);
                    aha ahaVar = new aha(context, "drive_backup_channel");
                    ahaVar.u.icon = R.drawable.ic_notification;
                    ahaVar.e = aha.b(context.getString(R.string.notification_drive_backup_missed_title));
                    ahaVar.f = aha.b(context.getString(R.string.notification_drive_backup_missed_text));
                    ahaVar.g = activity;
                    ahaVar.c(16);
                    Notification notificationA = ahaVar.a();
                    notificationA.getClass();
                    ohaVar.c(7103, notificationA);
                }
                break;
        }
        return woiVar;
    }
}
