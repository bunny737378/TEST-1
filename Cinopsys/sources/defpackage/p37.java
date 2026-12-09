package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.text.StaticLayout;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.autofill.AutofillId;
import com.cinopsys.movieshows.R;
import java.io.File;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: loaded from: classes.dex */
public abstract class p37 {
    public static Context a;
    public static Boolean b;

    public static final ColorSpace a(en2 en2Var) {
        ColorSpace colorSpaceF;
        ColorSpace colorSpaceL;
        if (e77.i(en2Var, in2.e)) {
            ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            fn2.d(colorSpace);
            return colorSpace;
        }
        if (e77.i(en2Var, in2.q)) {
            ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.ACES);
            fn2.d(colorSpace2);
            return colorSpace2;
        }
        if (e77.i(en2Var, in2.r)) {
            ColorSpace colorSpace3 = ColorSpace.get(ColorSpace.Named.ACESCG);
            fn2.d(colorSpace3);
            return colorSpace3;
        }
        if (e77.i(en2Var, in2.o)) {
            ColorSpace colorSpace4 = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
            fn2.d(colorSpace4);
            return colorSpace4;
        }
        if (e77.i(en2Var, in2.j)) {
            ColorSpace colorSpace5 = ColorSpace.get(ColorSpace.Named.BT2020);
            fn2.d(colorSpace5);
            return colorSpace5;
        }
        if (e77.i(en2Var, in2.i)) {
            ColorSpace colorSpace6 = ColorSpace.get(ColorSpace.Named.BT709);
            fn2.d(colorSpace6);
            return colorSpace6;
        }
        if (e77.i(en2Var, in2.t)) {
            ColorSpace colorSpace7 = ColorSpace.get(ColorSpace.Named.CIE_LAB);
            fn2.d(colorSpace7);
            return colorSpace7;
        }
        if (e77.i(en2Var, in2.s)) {
            ColorSpace colorSpace8 = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
            fn2.d(colorSpace8);
            return colorSpace8;
        }
        if (e77.i(en2Var, in2.k)) {
            ColorSpace colorSpace9 = ColorSpace.get(ColorSpace.Named.DCI_P3);
            fn2.d(colorSpace9);
            return colorSpace9;
        }
        if (e77.i(en2Var, in2.l)) {
            ColorSpace colorSpace10 = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
            fn2.d(colorSpace10);
            return colorSpace10;
        }
        if (e77.i(en2Var, in2.g)) {
            ColorSpace colorSpace11 = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
            fn2.d(colorSpace11);
            return colorSpace11;
        }
        if (e77.i(en2Var, in2.h)) {
            ColorSpace colorSpace12 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            fn2.d(colorSpace12);
            return colorSpace12;
        }
        if (e77.i(en2Var, in2.f)) {
            ColorSpace colorSpace13 = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
            fn2.d(colorSpace13);
            return colorSpace13;
        }
        if (e77.i(en2Var, in2.m)) {
            ColorSpace colorSpace14 = ColorSpace.get(ColorSpace.Named.NTSC_1953);
            fn2.d(colorSpace14);
            return colorSpace14;
        }
        if (e77.i(en2Var, in2.p)) {
            ColorSpace colorSpace15 = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
            fn2.d(colorSpace15);
            return colorSpace15;
        }
        if (e77.i(en2Var, in2.n)) {
            ColorSpace colorSpace16 = ColorSpace.get(ColorSpace.Named.SMPTE_C);
            fn2.d(colorSpace16);
            return colorSpace16;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34 && (colorSpaceL = o4.l(en2Var)) != null) {
            fn2.d(colorSpaceL);
            return colorSpaceL;
        }
        if (i >= 36 && (colorSpaceF = y4.f(en2Var)) != null) {
            fn2.d(colorSpaceF);
            return colorSpaceF;
        }
        if (!(en2Var instanceof ned)) {
            ColorSpace colorSpace17 = ColorSpace.get(ColorSpace.Named.SRGB);
            fn2.d(colorSpace17);
            return colorSpace17;
        }
        String str = en2Var.a;
        ned nedVar = (ned) en2Var;
        float[] fArrA = nedVar.d.a();
        wfi wfiVar = nedVar.g;
        ColorSpace.Rgb.TransferParameters transferParameters = wfiVar != null ? new ColorSpace.Rgb.TransferParameters(wfiVar.b, wfiVar.c, wfiVar.d, wfiVar.e, wfiVar.f, wfiVar.g, wfiVar.a) : null;
        float[] fArr = nedVar.i;
        final byte b2 = 0;
        if (transferParameters != null) {
            gn2.a();
            ColorSpace.Rgb rgb = new ColorSpace.Rgb(str, nedVar.h, fArrA, transferParameters);
            if (Float.isNaN(fArr[0]) || Arrays.equals(rgb.getTransform(), fArr)) {
                return fn2.d(rgb);
            }
            gn2.a();
            return fn2.d(new ColorSpace.Rgb(str, fArr, transferParameters));
        }
        gn2.a();
        float[] fArr2 = nedVar.h;
        final jed jedVar = nedVar.l;
        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: hn2
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d) {
                byte b3 = b2;
                jed jedVar2 = (jed) jedVar;
                switch (b3) {
                    case 0:
                        break;
                }
                return ((Number) jedVar2.j(Double.valueOf(d))).doubleValue();
            }
        };
        final jed jedVar2 = nedVar.o;
        final byte b3 = 1;
        return fn2.d(new ColorSpace.Rgb(str, fArr2, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: hn2
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d) {
                byte b4 = b3;
                jed jedVar3 = (jed) jedVar2;
                switch (b4) {
                    case 0:
                        break;
                }
                return ((Number) jedVar3.j(Double.valueOf(d))).doubleValue();
            }
        }, nedVar.e, nedVar.f));
    }

    public static final Bitmap b(rt6 rt6Var) {
        if (rt6Var instanceof hv) {
            return ((hv) rt6Var).a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final Bitmap c(int i, int i2, int i3, en2 en2Var) {
        return Bitmap.createBitmap((DisplayMetrics) null, i, i2, u(i3), true, a(en2Var));
    }

    public static Notification.Builder d(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    public static void e(Context context, wv0 wv0Var) {
        wv0Var.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            gn2.b();
            NotificationChannel notificationChannel = new NotificationChannel("trakt_sync_channel", context.getString(R.string.notification_channel_backend_sync, e77.m(context, wv0Var)), 2);
            notificationChannel.setDescription(context.getString(R.string.notification_channel_backend_sync_desc, e77.m(context, wv0Var)));
            notificationChannel.setShowBadge(false);
            gn2.b();
            NotificationChannel notificationChannel2 = new NotificationChannel("upcoming_releases_channel", context.getString(R.string.notification_channel_upcoming_releases), 3);
            notificationChannel2.setDescription(context.getString(R.string.notification_channel_upcoming_releases_desc));
            notificationChannel2.setShowBadge(true);
            gn2.b();
            NotificationChannel notificationChannel3 = new NotificationChannel("watching_now_channel_v2", context.getString(R.string.notification_channel_watching_now), 3);
            notificationChannel3.setDescription(context.getString(R.string.notification_channel_watching_now_desc));
            notificationChannel3.setShowBadge(false);
            notificationChannel3.setSound(null, null);
            gn2.b();
            NotificationChannel notificationChannel4 = new NotificationChannel("availability_channel", context.getString(R.string.notification_channel_availability), 3);
            notificationChannel4.setDescription(context.getString(R.string.notification_channel_availability_desc));
            notificationChannel4.setShowBadge(true);
            gn2.b();
            NotificationChannel notificationChannel5 = new NotificationChannel("drive_backup_channel", context.getString(R.string.notification_channel_drive_backup), 2);
            notificationChannel5.setDescription(context.getString(R.string.notification_channel_drive_backup_desc));
            notificationChannel5.setShowBadge(false);
            notificationManager.createNotificationChannels(bn1.O(notificationChannel, notificationChannel2, notificationChannel3, notificationChannel4, notificationChannel5));
            notificationManager.deleteNotificationChannel("watching_now_channel");
        }
    }

    public static Icon f(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    public static final int g(Bitmap bitmap) {
        int i;
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                if (config == Bitmap.Config.ALPHA_8) {
                    i = 1;
                } else if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
                    i = 2;
                } else {
                    i = (Build.VERSION.SDK_INT < 26 || config != Bitmap.Config.RGBA_F16) ? 4 : 8;
                }
                return height * i;
            }
        }
        throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
    }

    public static AutofillId h(View view) {
        return view.getAutofillId();
    }

    public static final boolean i(Bitmap.Config config) {
        return Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
    }

    public static synchronized boolean j(Context context) {
        Boolean boolValueOf;
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = a;
        if (context2 != null && (bool = b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        b = null;
        if (e9e.t()) {
            boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            b = boolValueOf;
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                boolValueOf = Boolean.TRUE;
                b = boolValueOf;
            } catch (ClassNotFoundException unused) {
                boolValueOf = Boolean.FALSE;
                b = boolValueOf;
            }
        }
        a = applicationContext;
        return boolValueOf.booleanValue();
    }

    public static void k(File file, File file2) throws IOException {
        Path path = file.toPath();
        Path path2 = file2.toPath();
        try {
            Files.move(path, path2, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException e) {
            path.getClass();
            path2.getClass();
            try {
                Files.move(path, path2, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e2) {
                gq4.G(e2, e);
                throw e2;
            }
        } catch (FileAlreadyExistsException e3) {
            path.getClass();
            path2.getClass();
            try {
                Files.move(path, path2, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e4) {
                gq4.G(e4, e3);
                throw e4;
            }
        }
    }

    public static void l(gt gtVar) {
        ViewParent parent = gtVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(gtVar, gtVar);
        }
    }

    public static Intent m(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i) {
        return ((i & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, null, i & 1) : context.registerReceiver(broadcastReceiver, intentFilter, es.g(context), null);
    }

    public static void n(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    public static void o(Notification.Builder builder, int i) {
        builder.setGroupAlertBehavior(i);
    }

    public static final void p(StaticLayout.Builder builder, int i) {
        builder.setJustificationMode(i);
    }

    public static void q(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    public static void r(Notification.Builder builder) {
        builder.setShortcutId(null);
    }

    public static void s(Notification.Builder builder) {
        builder.setTimeoutAfter(0L);
    }

    public static void t(Context context, Intent intent) {
        context.startForegroundService(intent);
    }

    public static final Bitmap.Config u(int i) {
        if (i == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i == 2) {
            return Bitmap.Config.RGB_565;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26 || i != 3) {
            return (i2 < 26 || i != 4) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.HARDWARE;
        }
        return Bitmap.Config.RGBA_F16;
    }

    public static final int v(Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444 || Build.VERSION.SDK_INT < 26) {
            return 0;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return 3;
        }
        return config == Bitmap.Config.HARDWARE ? 4 : 0;
    }
}
