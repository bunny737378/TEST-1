package defpackage;

import android.app.Notification;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zga extends eo4 {
    public final /* synthetic */ byte d;
    public Object e;

    public zga(byte b) {
        this.d = b;
        switch (b) {
            case 1:
                this.e = new ArrayList();
                break;
        }
    }

    @Override // defpackage.eo4
    public final void a(vx vxVar) {
        switch (this.d) {
            case 0:
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle((Notification.Builder) vxVar.b).setBigContentTitle(null).bigText((CharSequence) this.e);
                if (this.a) {
                    bigTextStyleBigText.setSummaryText((CharSequence) this.c);
                }
                break;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle((Notification.Builder) vxVar.b).setBigContentTitle(null);
                if (this.a) {
                    bigContentTitle.setSummaryText((CharSequence) this.c);
                }
                ArrayList arrayList = (ArrayList) this.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    bigContentTitle.addLine((CharSequence) obj);
                }
                break;
        }
    }

    @Override // defpackage.eo4
    public final String b() {
        switch (this.d) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    public final void c(String str) {
        if (str != null) {
            ((ArrayList) this.e).add(aha.b(str));
        }
    }

    public final void d(String str) {
        this.e = aha.b(str);
    }

    public final void e(String str) {
        this.c = aha.b(str);
        this.a = true;
    }
}
