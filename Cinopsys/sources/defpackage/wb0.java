package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;
import com.cinopsys.movieshows.R;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class wb0 {
    public final Context a;
    public final sb0 b;
    public final ef8 c;
    public final v4a d;
    public String e;

    public wb0(Context context, sb0 sb0Var) {
        context.getClass();
        sb0Var.getClass();
        this.a = context;
        this.b = sb0Var;
        this.c = new ef8("AppShortcutsPublisher");
        this.d = new v4a();
    }

    public static Bitmap a(Bitmap bitmap) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        if (iMin == bitmap.getWidth() && iMin == bitmap.getHeight()) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
        bitmapCreateBitmap.getClass();
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(String str, la3 la3Var) {
        tb0 tb0Var;
        Bitmap bitmap;
        Context context = this.a;
        if (la3Var instanceof tb0) {
            tb0Var = (tb0) la3Var;
            int i = tb0Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tb0Var.x = i - Integer.MIN_VALUE;
            } else {
                tb0Var = new tb0(this, la3Var);
            }
        } else {
            tb0Var = new tb0(this, la3Var);
        }
        Object objB = tb0Var.v;
        int i2 = tb0Var.x;
        try {
            if (i2 == 0) {
                d26.N(objB);
                if (str != null && !xcg.X0(str)) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = str;
                    hv6Var.c(s06.c(256, 256));
                    Bitmap.Config config = Bitmap.Config.RGB_565;
                    w25 w25Var = ov6.a;
                    hv6Var.b().a(ov6.b, config);
                    kv6 kv6VarA = hv6Var.a();
                    bzc bzcVarA = nsf.a(context);
                    tb0Var.x = 1;
                    objB = bzcVarA.b(kv6VarA, tb0Var);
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
            ti1 ti1Var = qt6VarA instanceof ti1 ? (ti1) qt6VarA : null;
            if (ti1Var != null && (bitmap = ti1Var.a) != null) {
                Bitmap bitmapA = a(bitmap);
                IconCompat iconCompat = new IconCompat(5);
                iconCompat.b = bitmapA;
                return iconCompat;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    public final jre c(qb0 qb0Var, int i, int i2) {
        String str = qb0Var.a;
        Context context = this.a;
        jre jreVar = new jre(context, str);
        String string = context.getString(i);
        kre kreVar = jreVar.a;
        kreVar.d = string;
        PorterDuff.Mode mode = IconCompat.k;
        kreVar.e = IconCompat.b(context.getResources(), context.getPackageName(), i2);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(qb0Var.c)).setPackage(context.getPackageName());
        intent.getClass();
        kreVar.c = new Intent[]{intent};
        return jreVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e7 A[Catch: Exception -> 0x01b4, CancellationException -> 0x01c3, all -> 0x01c5, TryCatch #2 {CancellationException -> 0x01c3, blocks: (B:14:0x0042, B:52:0x013b, B:53:0x013d, B:34:0x00e1, B:36:0x00e7, B:42:0x00fc, B:43:0x0107, B:44:0x010c, B:45:0x010d, B:46:0x0118, B:48:0x0124, B:54:0x0142, B:57:0x014c, B:58:0x0160, B:60:0x0166, B:62:0x016e, B:63:0x017d, B:64:0x0182, B:65:0x0183, B:67:0x018d, B:69:0x0193, B:70:0x0198, B:72:0x019e, B:74:0x01aa, B:76:0x01ae, B:77:0x01b3, B:19:0x0053, B:29:0x0083, B:33:0x00d0, B:27:0x0077), top: B:89:0x002c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc A[Catch: Exception -> 0x01b4, CancellationException -> 0x01c3, all -> 0x01c5, TryCatch #2 {CancellationException -> 0x01c3, blocks: (B:14:0x0042, B:52:0x013b, B:53:0x013d, B:34:0x00e1, B:36:0x00e7, B:42:0x00fc, B:43:0x0107, B:44:0x010c, B:45:0x010d, B:46:0x0118, B:48:0x0124, B:54:0x0142, B:57:0x014c, B:58:0x0160, B:60:0x0166, B:62:0x016e, B:63:0x017d, B:64:0x0182, B:65:0x0183, B:67:0x018d, B:69:0x0193, B:70:0x0198, B:72:0x019e, B:74:0x01aa, B:76:0x01ae, B:77:0x01b3, B:19:0x0053, B:29:0x0083, B:33:0x00d0, B:27:0x0077), top: B:89:0x002c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x010d A[Catch: Exception -> 0x01b4, CancellationException -> 0x01c3, all -> 0x01c5, TryCatch #2 {CancellationException -> 0x01c3, blocks: (B:14:0x0042, B:52:0x013b, B:53:0x013d, B:34:0x00e1, B:36:0x00e7, B:42:0x00fc, B:43:0x0107, B:44:0x010c, B:45:0x010d, B:46:0x0118, B:48:0x0124, B:54:0x0142, B:57:0x014c, B:58:0x0160, B:60:0x0166, B:62:0x016e, B:63:0x017d, B:64:0x0182, B:65:0x0183, B:67:0x018d, B:69:0x0193, B:70:0x0198, B:72:0x019e, B:74:0x01aa, B:76:0x01ae, B:77:0x01b3, B:19:0x0053, B:29:0x0083, B:33:0x00d0, B:27:0x0077), top: B:89:0x002c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0118 A[Catch: Exception -> 0x01b4, CancellationException -> 0x01c3, all -> 0x01c5, TryCatch #2 {CancellationException -> 0x01c3, blocks: (B:14:0x0042, B:52:0x013b, B:53:0x013d, B:34:0x00e1, B:36:0x00e7, B:42:0x00fc, B:43:0x0107, B:44:0x010c, B:45:0x010d, B:46:0x0118, B:48:0x0124, B:54:0x0142, B:57:0x014c, B:58:0x0160, B:60:0x0166, B:62:0x016e, B:63:0x017d, B:64:0x0182, B:65:0x0183, B:67:0x018d, B:69:0x0193, B:70:0x0198, B:72:0x019e, B:74:0x01aa, B:76:0x01ae, B:77:0x01b3, B:19:0x0053, B:29:0x0083, B:33:0x00d0, B:27:0x0077), top: B:89:0x002c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x013a A[EDGE_INSN: B:51:0x013a->B:52:0x013b BREAK  A[LOOP:0: B:34:0x00e1->B:53:0x013d]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:93:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x01c7: INVOKE (r12 I:t4a), (r4 I:java.lang.Object) INTERFACE call: t4a.g(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:456), block:B:87:0x01c7 */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0058: MOVE (r4 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]) (LINE:89), block:B:22:0x0058 */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb0.d(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(qb0 qb0Var, la3 la3Var) {
        vb0 vb0Var;
        if (la3Var instanceof vb0) {
            vb0Var = (vb0) la3Var;
            int i = vb0Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                vb0Var.y = i - Integer.MIN_VALUE;
            } else {
                vb0Var = new vb0(this, la3Var);
            }
        } else {
            vb0Var = new vb0(this, la3Var);
        }
        Object objB = vb0Var.w;
        int i2 = vb0Var.y;
        if (i2 == 0) {
            d26.N(objB);
            String str = qb0Var.e;
            vb0Var.v = qb0Var;
            vb0Var.y = 1;
            objB = b(str, vb0Var);
            Object obj = jc3.q;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qb0Var = vb0Var.v;
            d26.N(objB);
        }
        IconCompat iconCompatB = (IconCompat) objB;
        Context context = this.a;
        if (iconCompatB == null) {
            PorterDuff.Mode mode = IconCompat.k;
            context.getClass();
            iconCompatB = IconCompat.b(context.getResources(), context.getPackageName(), R.drawable.ic_shortcut_up_next);
        }
        jre jreVar = new jre(context, qb0Var.a);
        String str2 = qb0Var.d;
        if (str2 == null) {
            str2 = "";
        }
        kre kreVar = jreVar.a;
        kreVar.d = str2;
        kreVar.e = iconCompatB;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(qb0Var.c)).setPackage(context.getPackageName());
        intent.getClass();
        kreVar.c = new Intent[]{intent};
        return jreVar;
    }
}
