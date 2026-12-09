package defpackage;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.textclassifier.TextClassification;
import android.widget.Magnifier;

/* JADX INFO: loaded from: classes2.dex */
public final class kjb implements ijb {
    public static final kjb a = new kjb();
    public static final kjb b = new kjb();

    public static void d(aa3 aa3Var, final Context context, g0h g0hVar) {
        if (context == null) {
            return;
        }
        int i = g0hVar.c;
        final TextClassification textClassification = g0hVar.b;
        Drawable drawable = g0hVar.d;
        byte b2 = 1;
        if (i < 0) {
            aa3.b(aa3Var, new ut5() { // from class: vzg
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    return kjb.e(textClassification, (uu5) obj);
                }
            }, drawable != null ? new cz2(-1123224187, true, new zzg(drawable, (byte) 0)) : null, new et5() { // from class: wzg
                @Override // defpackage.et5
                public final Object b() throws PendingIntent.CanceledException {
                    bs.E(context, textClassification);
                    return woi.a;
                }
            }, 6);
        } else {
            final RemoteAction remoteAction = textClassification.getActions().get(i);
            aa3.b(aa3Var, new ut5() { // from class: xzg
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    return kjb.f(remoteAction, (uu5) obj);
                }
            }, drawable != null ? new cz2(1106162332, true, new zzg(drawable, b2)) : null, new et5() { // from class: yzg
                @Override // defpackage.et5
                public final Object b() throws PendingIntent.CanceledException {
                    kjb.g(remoteAction);
                    return woi.a;
                }
            }, 6);
        }
    }

    public static final String e(TextClassification textClassification, uu5 uu5Var) {
        uu5Var.i0(950061013);
        String strValueOf = String.valueOf(textClassification.getLabel());
        uu5Var.r(false);
        return strValueOf;
    }

    public static final String f(RemoteAction remoteAction, uu5 uu5Var) {
        uu5Var.i0(-1376593684);
        String string = remoteAction.getTitle().toString();
        uu5Var.r(false);
        return string;
    }

    public static final void g(RemoteAction remoteAction) throws PendingIntent.CanceledException {
        PendingIntent actionIntent = remoteAction.getActionIntent();
        if (Build.VERSION.SDK_INT >= 34) {
            o4.r(actionIntent);
        } else {
            actionIntent.send();
        }
    }

    @Override // defpackage.ijb
    public final boolean a() {
        return false;
    }

    @Override // defpackage.ijb
    public final hjb b(View view, boolean z, long j, float f, float f2, boolean z2, w04 w04Var, float f3) {
        return new jjb(new Magnifier(view));
    }

    public final void c(Drawable drawable, uu5 uu5Var, int i) {
        uu5Var.k0(257732500);
        int i2 = (uu5Var.i(drawable) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarP = ttf.p(pr9.q, ba3.e);
            boolean zI = uu5Var.i(drawable);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new tof((Object) drawable, (byte) 13);
                uu5Var.t0(objT);
            }
            tn1.a(0, uu5Var, bv3.r(sr9VarP, (gt5) objT));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(this, drawable, i, (byte) 26);
        }
    }
}
