package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class aha {
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public IconCompat h;
    public int i;
    public boolean k;
    public eo4 l;
    public int m;
    public int n;
    public boolean o;
    public String q;
    public Bundle r;
    public String s;
    public final boolean t;
    public final Notification u;
    public boolean v;
    public final ArrayList w;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean j = true;
    public boolean p = false;

    public aha(Context context, String str) {
        Notification notification = new Notification();
        this.u = notification;
        this.a = context;
        this.s = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.i = 0;
        this.w = new ArrayList();
        this.t = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Notification a() {
        Notification.Builder builder;
        Notification notificationBuild;
        ArrayList arrayList;
        vx vxVar = new vx();
        vxVar.d = new Bundle();
        vxVar.c = this;
        Context context = this.a;
        vxVar.e = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = p37.d(context, this.s);
            vxVar.b = builder;
        } else {
            builder = new Notification.Builder(context);
            vxVar.b = builder;
        }
        Notification notification = this.u;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(this.m, this.n, this.o);
        IconCompat iconCompat = this.h;
        builder.setLargeIcon(iconCompat == null ? null : e9e.H(iconCompat, context));
        builder.setSubText(null).setUsesChronometer(this.k).setPriority(this.i);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            wga wgaVar = (wga) obj;
            IconCompat iconCompatD = wgaVar.d();
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompatD != null ? e9e.H(iconCompatD, null) : null, wgaVar.g(), wgaVar.a());
            if (wgaVar.e() != null) {
                for (RemoteInput remoteInput : t4d.a(wgaVar.e())) {
                    builder2.addRemoteInput(remoteInput);
                }
            }
            Bundle bundle = wgaVar.c() != null ? new Bundle(wgaVar.c()) : new Bundle();
            bundle.putBoolean("android.support.allowGeneratedReplies", wgaVar.b());
            builder2.setAllowGeneratedReplies(wgaVar.b());
            bundle.putInt("android.support.action.semanticAction", 0);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 28) {
                l50.D(builder2, 0);
            }
            if (i2 >= 29) {
                es.l(builder2, false);
            }
            if (i2 >= 31) {
                zt.y(builder2, false);
            }
            if (i2 >= 37) {
                kt.b(builder2, 0);
                kt.e(builder2, 0);
            }
            bundle.putBoolean("android.support.action.showsUserInterface", wgaVar.f());
            builder2.addExtras(bundle);
            ((Notification.Builder) vxVar.b).addAction(builder2.build());
        }
        Bundle bundle2 = this.r;
        if (bundle2 != null) {
            ((Bundle) vxVar.d).putAll(bundle2);
        }
        ((Notification.Builder) vxVar.b).setShowWhen(this.j);
        ((Notification.Builder) vxVar.b).setLocalOnly(this.p);
        ((Notification.Builder) vxVar.b).setGroup(null);
        ((Notification.Builder) vxVar.b).setSortKey(null);
        ((Notification.Builder) vxVar.b).setGroupSummary(false);
        vxVar.a = false;
        ((Notification.Builder) vxVar.b).setCategory(this.q);
        ((Notification.Builder) vxVar.b).setColor(0);
        ((Notification.Builder) vxVar.b).setVisibility(0);
        ((Notification.Builder) vxVar.b).setPublicVersion(null);
        ((Notification.Builder) vxVar.b).setSound(notification.sound, notification.audioAttributes);
        int i3 = Build.VERSION.SDK_INT;
        ArrayList arrayList3 = this.w;
        ArrayList arrayList4 = this.c;
        if (i3 < 28) {
            if (arrayList4 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList4.size());
                Iterator it = arrayList4.iterator();
                if (it.hasNext()) {
                    lra.z(it.next());
                    throw null;
                }
            }
            if (arrayList != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList;
                } else {
                    xe0 xe0Var = new xe0(arrayList3.size() + arrayList.size());
                    xe0Var.addAll(arrayList);
                    xe0Var.addAll(arrayList3);
                    arrayList3 = new ArrayList(xe0Var);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                ((Notification.Builder) vxVar.b).addPerson((String) obj2);
            }
        }
        ArrayList arrayList5 = this.d;
        if (arrayList5.size() > 0) {
            Bundle bundle3 = this.r;
            if (bundle3 == null) {
                bundle3 = new Bundle();
                this.r = bundle3;
            }
            Bundle bundle4 = bundle3.getBundle("android.car.EXTENSIONS");
            if (bundle4 == null) {
                bundle4 = new Bundle();
            }
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                bundle6.putBundle(Integer.toString(i5), ck7.w((wga) arrayList5.get(i5)));
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            Bundle bundle7 = this.r;
            if (bundle7 == null) {
                bundle7 = new Bundle();
                this.r = bundle7;
            }
            bundle7.putBundle("android.car.EXTENSIONS", bundle4);
            ((Bundle) vxVar.d).putBundle("android.car.EXTENSIONS", bundle5);
        }
        ((Notification.Builder) vxVar.b).setExtras(this.r);
        ((Notification.Builder) vxVar.b).setRemoteInputHistory(null);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            p37.n((Notification.Builder) vxVar.b);
            p37.q((Notification.Builder) vxVar.b);
            p37.r((Notification.Builder) vxVar.b);
            p37.s((Notification.Builder) vxVar.b);
            p37.o((Notification.Builder) vxVar.b, 0);
            if (!TextUtils.isEmpty(this.s)) {
                ((Notification.Builder) vxVar.b).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i6 >= 28) {
            Iterator it2 = arrayList4.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                w46.o();
                throw null;
            }
        }
        if (i6 >= 29) {
            es.j((Notification.Builder) vxVar.b, this.t);
            es.k((Notification.Builder) vxVar.b);
        }
        if (i6 >= 36) {
            bha.a((Notification.Builder) vxVar.b);
        }
        if (this.v) {
            ((aha) vxVar.c).getClass();
            vxVar.a = true;
            ((Notification.Builder) vxVar.b).setVibrate(null);
            ((Notification.Builder) vxVar.b).setSound(null);
            int i7 = notification.defaults & (-4);
            notification.defaults = i7;
            ((Notification.Builder) vxVar.b).setDefaults(i7);
            if (i6 >= 26) {
                ((aha) vxVar.c).getClass();
                ((Notification.Builder) vxVar.b).setGroup("silent");
                p37.o((Notification.Builder) vxVar.b, 1);
            }
        }
        aha ahaVar = (aha) vxVar.c;
        eo4 eo4Var = ahaVar.l;
        if (eo4Var != null) {
            eo4Var.a(vxVar);
        }
        boolean z = vxVar.a;
        int i8 = Build.VERSION.SDK_INT;
        Notification.Builder builder3 = (Notification.Builder) vxVar.b;
        if (i8 >= 26) {
            notificationBuild = builder3.build();
        } else {
            notificationBuild = builder3.build();
            if (z != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && z == 2) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    notificationBuild.defaults &= -4;
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && z == 1) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    notificationBuild.defaults &= -4;
                }
            }
        }
        if (eo4Var != null) {
            ahaVar.l.getClass();
            Bundle bundleA = wj7.A(notificationBuild);
            if (bundleA != null) {
                if (eo4Var.a) {
                    bundleA.putCharSequence("android.summaryText", (CharSequence) eo4Var.c);
                }
                bundleA.putString("androidx.core.app.extra.COMPAT_TEMPLATE", eo4Var.b());
            }
        }
        return notificationBuild;
    }

    public final void c(int i) {
        this.u.flags |= i;
    }

    public final void d(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            Bitmap bitmapC0 = wj7.c0(this.a, bitmap);
            PorterDuff.Mode mode = IconCompat.k;
            bitmapC0.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.b = bitmapC0;
            iconCompat = iconCompat2;
        }
        this.h = iconCompat;
    }

    public final void e(eo4 eo4Var) {
        if (this.l != eo4Var) {
            this.l = eo4Var;
            if (((aha) eo4Var.b) != this) {
                eo4Var.b = this;
                e(eo4Var);
            }
        }
    }
}
