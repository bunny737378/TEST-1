package defpackage;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class k2l extends x5l {
    public final h2l A;
    public final h2l B;
    public final h2l C;
    public final h2l D;
    public final h2l E;
    public final h2l F;
    public char u;
    public long v;
    public String w;
    public final h2l x;
    public final h2l y;
    public final h2l z;

    public k2l(f4l f4lVar) {
        super(f4lVar);
        this.u = (char) 0;
        this.v = -1L;
        this.x = new h2l(this, 6, false, false);
        this.y = new h2l(this, 6, true, false);
        this.z = new h2l(this, 6, false, true);
        this.A = new h2l(this, 5, false, false);
        this.B = new h2l(this, 5, true, false);
        this.C = new h2l(this, 5, false, true);
        this.D = new h2l(this, 4, false, false);
        this.E = new h2l(this, 3, false, false);
        this.F = new h2l(this, 2, false, false);
    }

    public static i2l d0(String str) {
        if (str == null) {
            return null;
        }
        return new i2l(str);
    }

    public static String g0(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String strH0 = h0(obj, z);
        String strH1 = h0(obj2, z);
        String strH2 = h0(obj3, z);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strH0)) {
            sb.append(str2);
            sb.append(strH0);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strH1)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strH1);
        }
        if (!TextUtils.isEmpty(strH2)) {
            sb.append(str3);
            sb.append(strH2);
        }
        return sb.toString();
    }

    public static String h0(Object obj, boolean z) {
        String className;
        int iLastIndexOf;
        int iLastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            String str = cCharAt == '-' ? "-" : "";
            StringBuilder sb = new StringBuilder(str.length() + str.length() + length + 3 + String.valueOf(jRound2).length());
            bjb.B(sb, str, jRound, "...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof i2l) {
                return ((i2l) obj).a();
            }
            return z ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String canonicalName = f4l.class.getCanonicalName();
        String strSubstring = (TextUtils.isEmpty(canonicalName) || (iLastIndexOf2 = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, iLastIndexOf2);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (iLastIndexOf = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, iLastIndexOf)).equals(strSubstring)) {
                    sb2.append(": ");
                    sb2.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb2.toString();
    }

    @Override // defpackage.x5l
    public final boolean a0() {
        return false;
    }

    public final void e0(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(f0(), i)) {
            Log.println(i, f0(), g0(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        ual.p(str);
        n0l n0lVar = ((f4l) this.q).y;
        if (n0lVar == null) {
            Log.println(6, f0(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!n0lVar.t) {
                Log.println(6, f0(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i >= 9) {
                i = 8;
            }
            n0lVar.j0(new f2l(this, i, str, obj, obj2, obj3));
        }
    }

    public final String f0() {
        String str;
        synchronized (this) {
            str = this.w;
            if (str == null) {
                ((f4l) ((f4l) this.q).v.q).getClass();
                str = "FA";
                this.w = "FA";
            }
        }
        return str;
    }
}
