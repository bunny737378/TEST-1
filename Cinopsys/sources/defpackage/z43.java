package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z43 {
    public final boolean a = true;
    public String[] b;
    public String[] c;
    public boolean d;

    public final a53 a() {
        return new a53(this.a, this.d, this.b, this.c);
    }

    public final void b(cg2... cg2VarArr) {
        boolean z = this.a;
        if (!z) {
            ds.i("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(cg2VarArr.length);
        for (cg2 cg2Var : cg2VarArr) {
            arrayList.add(cg2Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!z) {
            ds.i("no cipher suites for cleartext connections");
        } else if (strArr2.length != 0) {
            this.b = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            ds.i("At least one cipher suite is required");
        }
    }

    public final void c(ceh... cehVarArr) {
        boolean z = this.a;
        if (!z) {
            ds.i("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(cehVarArr.length);
        for (ceh cehVar : cehVarArr) {
            arrayList.add(cehVar.q);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!z) {
            ds.i("no TLS versions for cleartext connections");
        } else if (strArr2.length != 0) {
            this.c = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            ds.i("At least one TLS version is required");
        }
    }
}
