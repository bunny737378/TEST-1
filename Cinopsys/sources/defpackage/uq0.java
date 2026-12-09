package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class uq0 extends me8 {
    public final long a;
    public final Integer b;
    public final no0 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final xq0 h;
    public final kq0 i;

    public uq0(long j, Integer num, no0 no0Var, long j2, byte[] bArr, String str, long j3, xq0 xq0Var, kq0 kq0Var) {
        this.a = j;
        this.b = num;
        this.c = no0Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = xq0Var;
        this.i = kq0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof me8)) {
            return false;
        }
        me8 me8Var = (me8) obj;
        uq0 uq0Var = (uq0) me8Var;
        if (this.a != uq0Var.a) {
            return false;
        }
        Integer num = uq0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        no0 no0Var = uq0Var.c;
        no0 no0Var2 = this.c;
        if (no0Var2 == null) {
            if (no0Var != null) {
                return false;
            }
        } else if (!no0Var2.equals(no0Var)) {
            return false;
        }
        if (this.d != uq0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (me8Var instanceof uq0 ? (uq0) me8Var : uq0Var).e)) {
            return false;
        }
        String str = uq0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != uq0Var.g) {
            return false;
        }
        xq0 xq0Var = uq0Var.h;
        xq0 xq0Var2 = this.h;
        if (xq0Var2 == null) {
            if (xq0Var != null) {
                return false;
            }
        } else if (!xq0Var2.equals(xq0Var)) {
            return false;
        }
        kq0 kq0Var = uq0Var.i;
        kq0 kq0Var2 = this.i;
        if (kq0Var2 == null) {
            return kq0Var == null;
        }
        return kq0Var2.equals(kq0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        no0 no0Var = this.c;
        int iHashCode2 = (iHashCode ^ (no0Var == null ? 0 : no0Var.hashCode())) * 1000003;
        long j2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (iHashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        xq0 xq0Var = this.h;
        int iHashCode5 = (i2 ^ (xq0Var == null ? 0 : xq0Var.hashCode())) * 1000003;
        kq0 kq0Var = this.i;
        return iHashCode5 ^ (kq0Var != null ? kq0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
