package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class pzk {
    public static final d2d p;
    public final i2d a;
    public final i2d b;
    public final qsf c;
    public final char[] d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final String k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final boolean o;

    static {
        fx6 fx6Var = nx6.t;
        Object[] objArr = new Object[24];
        objArr[0] = "Version";
        objArr[1] = "GoogleConsent";
        objArr[2] = "VendorConsent";
        objArr[3] = "VendorLegitimateInterest";
        objArr[4] = "gdprApplies";
        objArr[5] = "EnableAdvertiserConsentMode";
        objArr[6] = "PolicyVersion";
        objArr[7] = "PurposeConsents";
        objArr[8] = "PurposeOneTreatment";
        objArr[9] = "Purpose1";
        objArr[10] = "Purpose3";
        objArr[11] = "Purpose4";
        System.arraycopy(new String[]{"Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics"}, 0, objArr, 12, 12);
        zsk.p(24, objArr);
        p = nx6.m(24, objArr);
    }

    public pzk(SharedPreferences sharedPreferences) {
        int i;
        int i2;
        int i3;
        int i4;
        px6 px6Var;
        npi it;
        bnk bnkVar = bnk.t;
        ozk ozkVar = ozk.q;
        bnk bnkVar2 = bnk.u;
        ozk ozkVar2 = ozk.t;
        i2d i2dVarA = i2d.a(7, new Object[]{bnkVar, ozkVar, bnkVar2, ozkVar2, bnk.v, ozkVar, bnk.w, ozkVar, bnk.x, ozkVar2, bnk.y, ozkVar2, bnk.z, ozkVar2}, null);
        int i5 = rx6.u;
        qsf qsfVar = new qsf("CH");
        this.d = new char[5];
        this.a = i2dVarA;
        this.c = qsfVar;
        this.o = sharedPreferences.contains("IABTCF_TCString");
        int i6 = -1;
        try {
            i = sharedPreferences.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused) {
            i = -1;
        }
        this.e = i;
        try {
            try {
                try {
                    try {
                        i2 = sharedPreferences.getInt("IABTCF_PolicyVersion", -1);
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            bnk bnkVar3 = (bnk) it.next();
                            int iA = bnkVar3.a();
                            StringBuilder sb = new StringBuilder(String.valueOf(iA).length() + 28);
                            sb.append("IABTCF_PublisherRestrictions");
                            sb.append(iA);
                            String strB = b(sharedPreferences, sb.toString());
                            boolean zIsEmpty = TextUtils.isEmpty(strB);
                            cnk cnkVar = cnk.w;
                            if (!zIsEmpty && strB.length() >= 755) {
                                int iDigit = Character.digit(strB.charAt(754), 10);
                                cnk cnkVar2 = cnk.t;
                                if (iDigit < 0 || iDigit > cnk.values().length || iDigit == 0) {
                                    cnkVar = cnkVar2;
                                } else if (iDigit == 1) {
                                    cnkVar = cnk.u;
                                } else if (iDigit == 2) {
                                    cnkVar = cnk.v;
                                }
                            }
                            px6Var.g(bnkVar3, cnkVar);
                        }
                    } catch (ClassCastException unused2) {
                        i2 = -1;
                    }
                    i6 = sharedPreferences.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
                } catch (ClassCastException unused3) {
                }
                i3 = sharedPreferences.getInt("IABTCF_gdprApplies", -1);
            } catch (ClassCastException unused4) {
                i3 = -1;
            }
            i4 = sharedPreferences.getInt("IABTCF_PurposeOneTreatment", -1);
        } catch (ClassCastException unused5) {
            i4 = -1;
        }
        this.h = i2;
        this.g = i3;
        this.i = i4;
        this.f = i6;
        this.j = b(sharedPreferences, "IABTCF_PublisherCC");
        px6Var = new px6(4);
        g2d g2dVar = (g2d) i2dVarA.x;
        if (g2dVar == null) {
            g2d g2dVar2 = new g2d(i2dVarA, new h2d(i2dVarA.u, 0, i2dVarA.v));
            i2dVarA.x = g2dVar2;
            g2dVar = g2dVar2;
        }
        it = g2dVar.iterator();
        this.b = px6Var.b(true);
        this.k = b(sharedPreferences, "IABTCF_PurposeConsents");
        String strB2 = b(sharedPreferences, "IABTCF_VendorConsents");
        if (TextUtils.isEmpty(strB2) || strB2.length() < 755) {
            this.m = false;
        } else {
            this.m = strB2.charAt(754) == '1';
        }
        this.l = b(sharedPreferences, "IABTCF_PurposeLegitimateInterests");
        String strB3 = b(sharedPreferences, "IABTCF_VendorLegitimateInterests");
        if (TextUtils.isEmpty(strB3) || strB3.length() < 755) {
            this.n = false;
        } else {
            this.n = strB3.charAt(754) == '1';
        }
        this.d[0] = '2';
    }

    public static String b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final int g(bnk bnkVar) {
        if (bnkVar == bnk.t) {
            return 1;
        }
        if (bnkVar == bnk.v) {
            return 2;
        }
        if (bnkVar == bnk.w) {
            return 3;
        }
        return bnkVar == bnk.x ? 4 : -1;
    }

    public final boolean a(bnk bnkVar) {
        char c;
        ozk ozkVar;
        int iG = g(bnkVar);
        char[] cArr = this.d;
        if (iG > 0 && (this.g != 1 || this.f != 1)) {
            cArr[iG] = '2';
        }
        if (f(bnkVar) == cnk.t) {
            c = '3';
        } else {
            if (bnkVar == bnk.t && this.i == 1) {
                if (this.c.v.equals(this.j)) {
                    if (iG > 0 && cArr[iG] != '2') {
                        cArr[iG] = '1';
                    }
                    return true;
                }
            }
            i2d i2dVar = this.a;
            if (!i2dVar.containsKey(bnkVar) || (ozkVar = (ozk) i2dVar.get(bnkVar)) == null) {
                c = '0';
            } else {
                int iOrdinal = ozkVar.ordinal();
                cnk cnkVar = cnk.v;
                if (iOrdinal != 0) {
                    cnk cnkVar2 = cnk.u;
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return f(bnkVar) == cnkVar ? e(bnkVar) : d(bnkVar);
                        }
                        if (iOrdinal == 3) {
                            return f(bnkVar) == cnkVar2 ? d(bnkVar) : e(bnkVar);
                        }
                        c = '0';
                    } else if (f(bnkVar) != cnkVar2) {
                        return e(bnkVar);
                    }
                } else if (f(bnkVar) != cnkVar) {
                    return d(bnkVar);
                }
                c = '8';
            }
        }
        if (iG <= 0 || cArr[iG] == '2') {
            return false;
        }
        cArr[iG] = c;
        return false;
    }

    public final String c(bnk bnkVar) {
        String str = this.k;
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str) || str.length() < bnkVar.a()) ? "0" : String.valueOf(str.charAt(bnkVar.a() - 1));
        String str2 = this.l;
        if (!TextUtils.isEmpty(str2) && str2.length() >= bnkVar.a()) {
            strValueOf = String.valueOf(str2.charAt(bnkVar.a() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    public final boolean d(bnk bnkVar) {
        char c;
        int iG = g(bnkVar);
        char[] cArr = this.d;
        if (this.m) {
            String str = this.k;
            if (str.length() >= bnkVar.a()) {
                char cCharAt = str.charAt(bnkVar.a() - 1);
                boolean z = cCharAt == '1';
                if (iG > 0 && cArr[iG] != '2') {
                    cArr[iG] = cCharAt != '1' ? '6' : '1';
                }
                return z;
            }
            c = '0';
        } else {
            c = '4';
        }
        if (iG > 0 && cArr[iG] != '2') {
            cArr[iG] = c;
        }
        return false;
    }

    public final boolean e(bnk bnkVar) {
        char c;
        int iG = g(bnkVar);
        char[] cArr = this.d;
        if (this.n) {
            String str = this.l;
            if (str.length() >= bnkVar.a()) {
                char cCharAt = str.charAt(bnkVar.a() - 1);
                boolean z = cCharAt == '1';
                if (iG > 0 && cArr[iG] != '2') {
                    cArr[iG] = cCharAt != '1' ? '7' : '1';
                }
                return z;
            }
            c = '0';
        } else {
            c = '5';
        }
        if (iG > 0 && cArr[iG] != '2') {
            cArr[iG] = c;
        }
        return false;
    }

    public final cnk f(bnk bnkVar) {
        Object obj = this.b.get(bnkVar);
        if (obj == null) {
            obj = cnk.w;
        }
        return (cnk) obj;
    }
}
