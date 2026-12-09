package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public final class w62 implements x62 {
    public final wv0 a;
    public final Context b;
    public final o72 c;
    public final bzc d;
    public final jk3 e;
    public final hg7 f;
    public boolean g;
    public boolean h;
    public Bitmap i;
    public String j;
    public p4g k;

    public w62(wv0 wv0Var, Context context, o72 o72Var, bzc bzcVar, jk3 jk3Var, hg7 hg7Var) {
        wv0Var.getClass();
        context.getClass();
        o72Var.getClass();
        bzcVar.getClass();
        jk3Var.getClass();
        hg7Var.getClass();
        this.a = wv0Var;
        this.b = context;
        this.c = o72Var;
        this.d = bzcVar;
        this.e = jk3Var;
        this.f = hg7Var;
    }

    public final PendingIntent a(ze zeVar) {
        Intent intent;
        Integer num = zeVar.l;
        Integer num2 = zeVar.k;
        Integer num3 = zeVar.m;
        wv0 wv0Var = this.a;
        wv0Var.getClass();
        String str = zeVar.j;
        String strA = null;
        if (zeVar.d()) {
            strA = rv3.a("movie", wv0Var, zeVar.b, num3 != null ? String.valueOf(num3.intValue()) : null, null, false, 240);
        } else if (zeVar.b() && str != null) {
            strA = rv3.a("show", wv0Var, str, num3 != null ? String.valueOf(num3.intValue()) : null, null, false, 240);
            if (num2 != null && num != null) {
                StringBuilder sbO = b3.o(strA, xcg.L0(strA, '?') ? "&" : "?", "season=", num2, "&episode=");
                sbO.append(num);
                strA = sbO.toString();
            }
        }
        Context context = this.b;
        if (strA != null) {
            intent = new Intent("android.intent.action.VIEW", Uri.parse(strA));
            intent.setClass(context, MainActivity.class);
            intent.setFlags(335544320);
        } else {
            intent = new Intent(context, (Class<?>) MainActivity.class);
            intent.setFlags(335544320);
        }
        PendingIntent activity = PendingIntent.getActivity(context, 9999, intent, 201326592);
        activity.getClass();
        return activity;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, la3 la3Var) {
        s62 s62Var;
        if (la3Var instanceof s62) {
            s62Var = (s62) la3Var;
            int i = s62Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                s62Var.x = i - Integer.MIN_VALUE;
            } else {
                s62Var = new s62(this, la3Var);
            }
        } else {
            s62Var = new s62(this, la3Var);
        }
        Object objB = s62Var.v;
        int i2 = s62Var.x;
        try {
            if (i2 == 0) {
                d26.N(objB);
                if (str != null && !xcg.X0(str)) {
                    hv6 hv6Var = new hv6(this.b);
                    hv6Var.c = str;
                    hv6Var.c(s06.c(256, 256));
                    ov6.a(hv6Var);
                    kv6 kv6VarA = hv6Var.a();
                    bzc bzcVar = this.d;
                    s62Var.x = 1;
                    objB = bzcVar.b(kv6VarA, s62Var);
                    jc3 jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
            qt6 qt6VarA = ((pv6) objB).a();
            if (qt6VarA != null) {
                return qgl.n0(qt6VarA);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        t62 t62Var;
        Context context;
        pp6 pp6Var;
        if (la3Var instanceof t62) {
            t62Var = (t62) la3Var;
            int i = t62Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                t62Var.z = i - Integer.MIN_VALUE;
            } else {
                t62Var = new t62(this, la3Var);
            }
        } else {
            t62Var = new t62(this, la3Var);
        }
        Object obj = t62Var.x;
        int i2 = t62Var.z;
        if (i2 == 0) {
            d26.N(obj);
            pp6 pp6Var2 = pp6.F;
            ba1 ba1Var = this.f.f;
            t62Var.v = pp6Var2;
            context = this.b;
            t62Var.w = context;
            t62Var.z = 1;
            Object objV = bf3.v(ba1Var, t62Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
            pp6Var = pp6Var2;
            obj = objV;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            context = t62Var.w;
            pp6Var = t62Var.v;
            d26.N(obj);
        }
        pp6Var.getClass();
        return pp6.s(context, (kb0) obj);
    }

    public final void d() {
        Vibrator defaultVibrator;
        int i = Build.VERSION.SDK_INT;
        Context context = this.b;
        if (i >= 31) {
            VibratorManager vibratorManagerG = z4.g(context.getSystemService(z4.o()));
            defaultVibrator = vibratorManagerG != null ? vibratorManagerG.getDefaultVibrator() : null;
        } else {
            defaultVibrator = (Vibrator) context.getSystemService(Vibrator.class);
        }
        if (defaultVibrator != null) {
            if (i >= 29) {
                defaultVibrator.vibrate(VibrationEffect.createPredefined(1));
            } else if (i >= 26) {
                defaultVibrator.vibrate(VibrationEffect.createOneShot(50L, -1));
            } else {
                defaultVibrator.vibrate(50L);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0085, code lost:
    
        if (r11 == r6) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.ze r10, defpackage.la3 r11) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w62.e(ze, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ze zeVar, la3 la3Var) {
        v62 v62Var;
        ze zeVar2;
        w62 w62Var;
        ze zeVar3;
        Bitmap bitmap;
        Object objC;
        ze zeVar4;
        Bitmap bitmap2;
        Notification notificationA;
        NotificationManager notificationManager;
        if (la3Var instanceof v62) {
            v62Var = (v62) la3Var;
            int i = v62Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                v62Var.z = i - Integer.MIN_VALUE;
            } else {
                v62Var = new v62(this, la3Var);
            }
        } else {
            v62Var = new v62(this, la3Var);
        }
        Object objX = v62Var.x;
        int i2 = v62Var.z;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objX);
            v62Var.v = zeVar;
            v62Var.w = this;
            v62Var.z = 1;
            objX = e9e.x(zeVar, this.a, this.e, v62Var);
            if (objX != jc3Var) {
                zeVar2 = zeVar;
                w62Var = this;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            w62Var = (w62) v62Var.w;
            zeVar2 = v62Var.v;
            d26.N(objX);
        } else {
            if (i2 == 2) {
                zeVar3 = v62Var.v;
                d26.N(objX);
                bitmap = (Bitmap) objX;
                v62Var.v = zeVar3;
                v62Var.w = bitmap;
                v62Var.z = 3;
                objC = c(v62Var);
                if (objC != jc3Var) {
                    zeVar4 = zeVar3;
                    bitmap2 = bitmap;
                    objX = objC;
                }
                return jc3Var;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bitmap2 = (Bitmap) v62Var.w;
            zeVar4 = v62Var.v;
            d26.N(objX);
        }
        Context context = (Context) objX;
        Context context2 = this.b;
        aha ahaVar = new aha(context2, "watching_now_channel_v2");
        ahaVar.u.icon = R.drawable.ic_notification;
        ahaVar.e = aha.b(context.getString(R.string.notification_check_in_complete));
        ahaVar.f = aha.b(context.getString(R.string.notification_watched_format, zeVar4.d));
        ahaVar.d(bitmap2);
        ahaVar.c(16);
        ahaVar.g = a(zeVar4);
        ahaVar.i = 0;
        notificationA = ahaVar.a();
        notificationA.getClass();
        notificationManager = (NotificationManager) context2.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.notify(9998, notificationA);
        }
        return woi.a;
        v62Var.v = zeVar2;
        v62Var.w = null;
        v62Var.z = 2;
        objX = w62Var.b((String) objX, v62Var);
        if (objX != jc3Var) {
            zeVar3 = zeVar2;
            bitmap = (Bitmap) objX;
            v62Var.v = zeVar3;
            v62Var.w = bitmap;
            v62Var.z = 3;
            objC = c(v62Var);
            if (objC != jc3Var) {
                zeVar4 = zeVar3;
                bitmap2 = bitmap;
                objX = objC;
                Context context3 = (Context) objX;
                Context context4 = this.b;
                aha ahaVar2 = new aha(context4, "watching_now_channel_v2");
                ahaVar2.u.icon = R.drawable.ic_notification;
                ahaVar2.e = aha.b(context3.getString(R.string.notification_check_in_complete));
                ahaVar2.f = aha.b(context3.getString(R.string.notification_watched_format, zeVar4.d));
                ahaVar2.d(bitmap2);
                ahaVar2.c(16);
                ahaVar2.g = a(zeVar4);
                ahaVar2.i = 0;
                notificationA = ahaVar2.a();
                notificationA.getClass();
                notificationManager = (NotificationManager) context4.getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    notificationManager.notify(9998, notificationA);
                }
                return woi.a;
            }
        }
        return jc3Var;
    }
}
