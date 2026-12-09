package defpackage;

import android.net.Uri;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class weg {
    public final String a;
    public final Date b;
    public final Date c;
    public final Date d;
    public final kag e;
    public final Date f;
    public final boolean g;
    public final Date h;
    public final Date i;
    public final y0b j;
    public final jcb k;
    public final Date l;
    public final String m;
    public final Date n;
    public final String o;
    public final sqb p;
    public final String q;
    public final Uri r;
    public final Date s;
    public final boolean t;
    public final boolean u;

    public weg(String str, Date date, cfg cfgVar) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        date.getClass();
        cfgVar.getClass();
        Date date2 = cfgVar.a;
        Date date3 = cfgVar.b;
        Date date4 = cfgVar.c;
        kag kagVar = cfgVar.d;
        boolean z = cfgVar.e;
        Date date5 = cfgVar.f;
        Date date6 = cfgVar.g;
        Date date7 = cfgVar.h;
        y0b y0bVar = cfgVar.i;
        jcb jcbVar = cfgVar.j;
        Date date8 = cfgVar.k;
        String str2 = cfgVar.l;
        Date date9 = cfgVar.m;
        String str3 = cfgVar.n;
        bfg bfgVar = cfgVar.o;
        sqb sqbVarA = bfgVar != null ? bfgVar.a(locale) : null;
        String str4 = cfgVar.p;
        String str5 = cfgVar.q;
        Uri uri = str5 != null ? Uri.parse(str5) : null;
        date2.getClass();
        kagVar.getClass();
        y0bVar.getClass();
        jcbVar.getClass();
        this.a = str;
        this.b = date2;
        this.c = date3;
        this.d = date4;
        this.e = kagVar;
        this.f = date5;
        this.g = z;
        this.h = date6;
        this.i = date7;
        this.j = y0bVar;
        this.k = jcbVar;
        this.l = date8;
        this.m = str2;
        this.n = date9;
        this.o = str3;
        this.p = sqbVarA;
        this.q = str4;
        this.r = uri;
        this.s = date;
        int i = pq3.b;
        this.t = ae0.k(date4, date).a;
        boolean z2 = false;
        boolean z3 = kagVar == kag.PROMOTIONAL;
        boolean z4 = date4 == null;
        boolean z5 = date5 != null;
        boolean z6 = date6 != null;
        boolean z7 = jcbVar == jcb.PREPAID;
        if (!z3 && !z4 && !z5 && !z6 && !z7) {
            z2 = true;
        }
        this.u = z2;
    }

    public final String toString() {
        return ycg.m0("\n            SubscriptionInfo {\n                purchaseDate: " + this.b + ",\n                originalPurchaseDate: " + this.c + ",\n                expiresDate: " + this.d + ",\n                store: " + this.e + ",\n                isSandbox: " + this.g + ",\n                unsubscribeDetectedAt: " + this.f + ",\n                billingIssuesDetectedAt: " + this.h + ",\n                gracePeriodExpiresDate: " + this.i + ",\n                ownershipType: " + this.j + ",\n                periodType: " + this.k + ",\n                refundedAt: " + this.l + ",\n                storeTransactionId: " + this.m + ",\n                isActive: " + this.t + ",\n                willRenew: " + this.u + ",\n                price: " + this.p + ",\n                productPlanIdentifier: " + this.q + ",\n                displayName: " + this.o + ",\n                autoResumeDate: " + this.n + ",\n                managementURL: " + this.r + ",\n                requestDate: " + this.s + ",\n                productIdentifier: " + this.a + "\n            }\n        ");
    }
}
