package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class vjk implements sj9, sk9, yj9, kfg, lh0, n67, hd4 {
    public static vjk t;
    public static final iv5 u = new iv5(1);
    public Object q;

    public vjk(Context context, byte b) {
        String strD;
        switch (b) {
            case 20:
                context.getClass();
                JSONObject jSONObject = new JSONObject();
                this.q = jSONObject;
                j(0, "autoplay");
                j(0, "mute");
                j(0, "controls");
                j(1, "enablejsapi");
                j(0, "fs");
                String str = "https://" + context.getPackageName();
                try {
                    jSONObject.put("origin", str);
                    j(0, "rel");
                    j(3, "iv_load_policy");
                    j(0, "cc_load_policy");
                    return;
                } catch (JSONException unused) {
                    throw new RuntimeException("Illegal JSON value origin: ".concat(str));
                }
            default:
                eag eagVarA = eag.a(context);
                this.q = eagVarA;
                eagVarA.b();
                String strD2 = eagVarA.d("defaultGoogleSignInAccount");
                if (TextUtils.isEmpty(strD2) || (strD = eagVarA.d(eag.f("googleSignInOptions", strD2))) == null) {
                    return;
                }
                try {
                    GoogleSignInOptions.d(strD);
                    return;
                } catch (JSONException unused2) {
                    return;
                }
        }
    }

    public static vjk A(float f, float f2, float f3) {
        return new vjk(AccessibilityNodeInfo.RangeInfo.obtain(1, f, f2, f3));
    }

    public static synchronized vjk D(Context context) {
        vjk vjkVar;
        Context applicationContext = context.getApplicationContext();
        synchronized (vjk.class) {
            try {
                vjkVar = t;
                if (vjkVar == null) {
                    vjkVar = new vjk(applicationContext, (byte) 0);
                    t = vjkVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return vjkVar;
        return vjkVar;
    }

    public static ztk p() {
        return new ztk((Object) new BitSet(), (byte) 7);
    }

    public final void B(lq0 lq0Var) {
        this.q = lq0Var;
    }

    public final void C(List list) {
        if (list != null) {
            this.q = list;
        } else {
            vbd.s("Null rolloutAssignments");
        }
    }

    public final synchronized void E() {
        eag eagVar = (eag) this.q;
        ReentrantLock reentrantLock = eagVar.a;
        reentrantLock.lock();
        try {
            eagVar.b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.sk9
    public final void a(uj9 uj9Var, boolean z) {
        s70 s70Var;
        t70 t70Var = (t70) this.q;
        uj9 uj9VarL = uj9Var.l();
        int i = 0;
        boolean z2 = uj9VarL != uj9Var;
        if (z2) {
            uj9Var = uj9VarL;
        }
        s70[] s70VarArr = t70Var.b0;
        int length = s70VarArr != null ? s70VarArr.length : 0;
        while (true) {
            if (i < length) {
                s70Var = s70VarArr[i];
                if (s70Var != null && s70Var.h == uj9Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                s70Var = null;
                break;
            }
        }
        if (s70Var != null) {
            if (!z2) {
                t70Var.w(s70Var, z);
            } else {
                t70Var.u(s70Var.a, s70Var, uj9VarL);
                t70Var.w(s70Var, true);
            }
        }
    }

    @Override // defpackage.sj9
    public final boolean b(uj9 uj9Var, MenuItem menuItem) {
        je jeVar = ((ActionMenuView) this.q).R;
        if (jeVar == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((z8a) jeVar).t).b0.u).iterator();
        while (it.hasNext()) {
            if (((qq5) it.next()).a.o()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.n67
    public final void c(char c) {
        ((pyc) this.q).l(c);
    }

    @Override // defpackage.yj9
    public final void d(uj9 uj9Var, zj9 zj9Var) {
        ((p02) this.q).x.removeCallbacksAndMessages(uj9Var);
    }

    @Override // defpackage.hd4
    public final zy3 e() {
        return (az3) this.q;
    }

    @Override // defpackage.n67
    public final void f(String str) {
        str.getClass();
        pyc pycVar = (pyc) this.q;
        pycVar.l(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            String[] strArr = ncg.a;
            if (cCharAt < strArr.length && strArr[cCharAt] != null) {
                pycVar.i(i, i2, str);
                String str2 = strArr[cCharAt];
                str2.getClass();
                pycVar.i(0, str2.length(), str2);
                i = i2 + 1;
            }
        }
        pycVar.i(i, str.length(), str);
        pycVar.l(34);
    }

    @Override // defpackage.sj9
    public final void g(uj9 uj9Var) {
        vmb vmbVar = ((ActionMenuView) this.q).M;
        if (vmbVar != null) {
            vmbVar.g(uj9Var);
        }
    }

    @Override // defpackage.n67
    public final void h(String str) {
        str.getClass();
        ((pyc) this.q).I(str);
    }

    @Override // defpackage.lh0
    public final Object i(Object obj, Object obj2) {
        String str = (String) obj2;
        str.getClass();
        j5a j5aVar = (j5a) this.q;
        gqi gqiVar = j5aVar.a;
        nfc nfcVar = gqiVar.a;
        List list = j5aVar.b;
        Integer num = (Integer) nfcVar.i(obj, Integer.valueOf(list.indexOf(str) + (gqiVar.b ? 1 : 0)));
        if (num != null) {
            return (String) list.get(num.intValue() - (gqiVar.b ? 1 : 0));
        }
        return null;
    }

    public final void j(int i, String str) {
        try {
            ((JSONObject) this.q).put(str, i);
        } catch (JSONException unused) {
            throw new RuntimeException("Illegal JSON value " + str + ": " + i);
        }
    }

    public final aq0 k() {
        List list = (List) this.q;
        if (list != null) {
            return new aq0(list);
        }
        ds.r("Missing required properties: rolloutAssignments");
        return null;
    }

    @Override // defpackage.yj9
    public final void l(uj9 uj9Var, zj9 zj9Var) {
        p02 p02Var = (p02) this.q;
        Handler handler = p02Var.x;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = p02Var.z;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (uj9Var == ((o02) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new n02(this, i2 < arrayList.size() ? (o02) arrayList.get(i2) : null, zj9Var, uj9Var, (byte) 0), uj9Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.kfg
    public final nfl m(Object obj) {
        mce mceVar = (mce) obj;
        ne3 ne3Var = ((ke3) this.q).e;
        if (mceVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return leg.l0(null);
        }
        fe3 fe3Var = ne3.u;
        return leg.Y0(Arrays.asList(ne3Var.h(), ne3Var.m.i(null, (eg3) ne3Var.e.t)));
    }

    @Override // defpackage.sk9
    public final boolean n(uj9 uj9Var) {
        Window.Callback callback;
        t70 t70Var = (t70) this.q;
        if (uj9Var != uj9Var.l() || !t70Var.V || (callback = t70Var.D.getCallback()) == null || t70Var.g0) {
            return true;
        }
        callback.onMenuOpened(108, uj9Var);
        return true;
    }

    public final mq0 o() {
        return new mq0((lq0) this.q);
    }

    public final void q() {
        bv3.j((hc3) this.q, null);
    }

    public final long r() {
        long j = ((Parcel) this.q).readLong();
        long j2 = 63 & j;
        return j2 >= 16 ? (j & (-64)) | (j2 + 1) : j;
    }

    public final long s() {
        long j;
        Parcel parcel = (Parcel) this.q;
        byte b = parcel.readByte();
        if (b == 1) {
            j = 4294967296L;
        } else {
            j = b == 2 ? 8589934592L : 0L;
        }
        return f6h.a(j, 0L) ? qt.M(Float.NaN, 0L) : qt.M(parcel.readFloat(), j);
    }

    public final di4 t(String str) {
        return new di4(this, str);
    }

    public final ei4 u(String str) {
        return new ei4(this, str);
    }

    public final Typeface v() {
        return (Typeface) this.q;
    }

    public final vc0 w() {
        u uVar = (u) this.q;
        if (!(uVar instanceof s3b)) {
            return new vc0((byte) 4);
        }
        ArrayList arrayList = ((s3b) uVar).b.b;
        vc0 vc0Var = new vc0((byte) 4);
        vc0Var.b.addAll(arrayList);
        return vc0Var;
    }

    @Override // defpackage.n67
    public final void writeLong(long j) {
        ((pyc) this.q).b0(j);
    }

    public final Object x(String str) {
        rj8 rj8VarB;
        Object key;
        dk8 dk8Var = (dk8) this.q;
        do {
            if (str == null) {
                rj8VarB = null;
            } else {
                int iA = dk8Var.a(str);
                rj8VarB = dk8Var.b(iA).b(iA, str);
            }
            if (rj8VarB != null && (key = rj8VarB.getKey()) != null) {
                return key;
            }
        } while (((nj8) dk8Var.putIfAbsent(str, nj8.q)) != null);
        return str;
    }

    public final fi4 y() {
        return new fi4((gi4) this.q, "GET", "files", null, bb5.class);
    }

    public final ztk z() {
        return new ztk(((BitSet) this.q).clone(), (byte) 7);
    }

    public /* synthetic */ vjk(Object obj) {
        this.q = obj;
    }

    public /* synthetic */ vjk(char c) {
    }

    public vjk(ztk ztkVar) {
        this.q = (BitSet) ztkVar.t;
    }

    public vjk(g4d g4dVar) {
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        this.q = bv3.a(i53.G(ufgVarQ, gx3.u));
    }

    public vjk(byte b) {
        yk9 yk9Var;
        switch (b) {
            case 9:
                this.q = new z8a((byte) 17);
                break;
            default:
                ufc ufcVar = ufc.c;
                try {
                    yk9Var = (yk9) Class.forName("androidx.glance.appwidget.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    yk9Var = u;
                }
                yk9[] yk9VarArr = {iv5.b, yk9Var};
                vi8 vi8Var = new vi8();
                vi8Var.a = yk9VarArr;
                Charset charset = k67.a;
                this.q = vi8Var;
                break;
        }
    }

    public vjk(oe5 oe5Var) {
        oe5Var.getClass();
        this.q = oe5Var;
    }
}
