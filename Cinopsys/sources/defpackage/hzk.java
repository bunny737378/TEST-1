package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hzk {
    public static final hzk f = new hzk((Boolean) null, 100, (Boolean) null, (String) null);
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap e;

    public hzk(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(kzk.class);
        this.e = enumMap;
        lzk lzkVar = lzk.c;
        enumMap.put(kzk.v, bool == null ? izk.t : bool.booleanValue() ? izk.w : izk.v);
        this.a = i;
        this.b = e();
        this.c = bool2;
        this.d = str;
    }

    public static hzk b(String str) {
        if (str == null || str.length() <= 0) {
            return f;
        }
        String[] strArrSplit = str.split(":");
        int i = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(kzk.class);
        kzk[] kzkVarArr = jzk.DMA.q;
        int length = kzkVarArr.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            enumMap.put(kzkVarArr[i3], lzk.e(strArrSplit[i2].charAt(0)));
            i3++;
            i2++;
        }
        return new hzk(enumMap, i, (Boolean) null, (String) null);
    }

    public static hzk c(int i, Bundle bundle) {
        if (bundle == null) {
            return new hzk((Boolean) null, i, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(kzk.class);
        for (kzk kzkVar : jzk.DMA.q) {
            enumMap.put(kzkVar, lzk.d(bundle.getString(kzkVar.q)));
        }
        return new hzk(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static Boolean d(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int iOrdinal = lzk.d(bundle.getString("ad_personalization")).ordinal();
        if (iOrdinal == 2) {
            return Boolean.FALSE;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    public final izk a() {
        izk izkVar = (izk) this.e.get(kzk.v);
        return izkVar == null ? izk.t : izkVar;
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        for (kzk kzkVar : jzk.DMA.q) {
            sb.append(':');
            sb.append(lzk.h((izk) this.e.get(kzkVar)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hzk)) {
            return false;
        }
        hzk hzkVar = (hzk) obj;
        if (this.b.equalsIgnoreCase(hzkVar.b) && Objects.equals(this.c, hzkVar.c)) {
            return Objects.equals(this.d, hzkVar.d);
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Boolean bool = this.c;
        if (bool == null) {
            i = 3;
        } else {
            i = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.b.hashCode() + (i * 29);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(lzk.a(this.a));
        for (kzk kzkVar : jzk.DMA.q) {
            sb.append(',');
            sb.append(kzkVar.q);
            sb.append('=');
            izk izkVar = (izk) this.e.get(kzkVar);
            if (izkVar == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = izkVar.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public hzk(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(kzk.class);
        this.e = enumMap2;
        enumMap2.putAll(enumMap);
        this.a = i;
        this.b = e();
        this.c = bool;
        this.d = str;
    }
}
