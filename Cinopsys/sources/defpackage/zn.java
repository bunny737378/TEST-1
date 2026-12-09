package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zn implements oag {
    public final String a;
    public final ntb b;
    public final String c;
    public final String d;
    public final String e;
    public final xbb f;
    public final sqb g;
    public final String h;
    public final xbb i;
    public final JSONObject j;
    public final hqb k;

    public zn(String str, ntb ntbVar, String str2, String str3, String str4, xbb xbbVar, sqb sqbVar, String str5, xbb xbbVar2, JSONObject jSONObject, hqb hqbVar) {
        ntbVar.getClass();
        this.a = str;
        this.b = ntbVar;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = xbbVar;
        this.g = sqbVar;
        this.h = str5;
        this.i = xbbVar2;
        this.j = jSONObject;
        this.k = hqbVar;
    }

    @Override // defpackage.oag
    public final ntb a() {
        return this.b;
    }

    @Override // defpackage.oag
    public final blc b() {
        return new yn(this);
    }

    @Override // defpackage.oag
    public final hqb c() {
        return this.k;
    }

    @Override // defpackage.oag
    public final sqb d() {
        return this.g;
    }

    @Override // defpackage.oag
    public final dfg e() {
        return null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zn) && new lv2(this).equals(new lv2((zn) obj));
    }

    @Override // defpackage.oag
    public final xbb f() {
        return this.f;
    }

    @Override // defpackage.oag
    public final efg g() {
        return null;
    }

    @Override // defpackage.oag
    public final String getId() {
        return this.a;
    }

    @Override // defpackage.oag
    public final String getTitle() {
        return this.d;
    }

    @Override // defpackage.oag
    public final oag h(hqb hqbVar) {
        return new zn(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, hqbVar);
    }

    public final int hashCode() {
        return new lv2(this).hashCode();
    }

    public final String toString() {
        return "AmazonStoreProduct(id=" + this.a + ", type=" + this.b + ", name=" + this.c + ", title=" + this.d + ", description=" + this.e + ", period=" + this.f + ", price=" + this.g + ", subscriptionOptions=null, defaultOption=null, iconUrl=" + this.h + ", freeTrialPeriod=" + this.i + ", originalProductJSON=" + this.j + ", presentedOfferingContext=" + this.k + ')';
    }
}
