package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class gwg extends u {
    public final ewg a = new ewg();
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;

    public gwg(ArrayList arrayList, v1g v1gVar) {
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.d = true;
        this.c = arrayList;
        arrayList2.add(v1gVar);
    }

    public static ArrayList l(v1g v1gVar) {
        CharSequence charSequence = v1gVar.a;
        int iR = jz1.R(0, charSequence.length(), charSequence);
        int length = charSequence.length();
        if (charSequence.charAt(iR) == '|') {
            iR++;
            length = jz1.S(charSequence.length() - 1, iR, charSequence) + 1;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = iR;
        while (iR < length) {
            char cCharAt = charSequence.charAt(iR);
            if (cCharAt == '\\') {
                int i2 = iR + 1;
                if (i2 >= length || charSequence.charAt(i2) != '|') {
                    sb.append('\\');
                } else {
                    sb.append('|');
                    iR = i2;
                }
            } else if (cCharAt != '|') {
                sb.append(cCharAt);
            } else {
                arrayList.add(new v1g(sb.toString(), v1gVar.a(i, iR).b));
                sb.setLength(0);
                i = iR + 1;
            }
            iR++;
        }
        if (sb.length() > 0) {
            arrayList.add(new v1g(sb.toString(), v1gVar.a(i, v1gVar.a.length()).b));
        }
        return arrayList;
    }

    @Override // defpackage.u
    public final void a(v1g v1gVar) {
        this.b.add(v1gVar);
    }

    @Override // defpackage.u
    public final boolean d() {
        return this.d;
    }

    @Override // defpackage.u
    public final aj1 f() {
        return this.a;
    }

    @Override // defpackage.u
    public final void i(v17 v17Var) {
        ewg ewgVar = this.a;
        List listD = ewgVar.d();
        y1g y1gVar = !listD.isEmpty() ? (y1g) listD.get(0) : null;
        kwg kwgVar = new kwg();
        if (y1gVar != null) {
            kwgVar.b(y1gVar);
        }
        ewgVar.c(kwgVar);
        xwg xwgVar = new xwg();
        xwgVar.g(kwgVar.d());
        kwgVar.c(xwgVar);
        ArrayList arrayList = this.b;
        ArrayList arrayListL = l((v1g) arrayList.get(0));
        int size = arrayListL.size();
        for (int i = 0; i < size; i++) {
            jwg jwgVarK = k((v1g) arrayListL.get(i), i, v17Var);
            jwgVarK.g = true;
            xwgVar.c(jwgVarK);
        }
        int i2 = 2;
        hwg hwgVar = null;
        while (i2 < arrayList.size()) {
            v1g v1gVar = (v1g) arrayList.get(i2);
            y1g y1gVar2 = i2 < listD.size() ? (y1g) listD.get(i2) : null;
            ArrayList arrayListL2 = l(v1gVar);
            xwg xwgVar2 = new xwg();
            if (y1gVar2 != null) {
                xwgVar2.b(y1gVar2);
            }
            int i3 = 0;
            while (i3 < size) {
                xwgVar2.c(k(i3 < arrayListL2.size() ? (v1g) arrayListL2.get(i3) : new v1g("", null), i3, v17Var));
                i3++;
            }
            if (hwgVar == null) {
                hwgVar = new hwg();
                ewgVar.c(hwgVar);
            }
            hwgVar.c(xwgVar2);
            hwgVar.b(y1gVar2);
            i2++;
        }
    }

    @Override // defpackage.u
    public final bj1 j(de4 de4Var) {
        CharSequence charSequence = de4Var.a.a;
        int iZ = jz1.z('|', charSequence, de4Var.f);
        if (iZ == -1) {
            return null;
        }
        if (iZ != de4Var.f || jz1.R(iZ + 1, charSequence.length(), charSequence) != charSequence.length()) {
            return bj1.a(de4Var.c);
        }
        this.d = false;
        return null;
    }

    public final jwg k(v1g v1gVar, int i, v17 v17Var) {
        jwg jwgVar = new jwg();
        y1g y1gVar = v1gVar.b;
        if (y1gVar != null) {
            jwgVar.b(y1gVar);
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            jwgVar.h = ((fwg) arrayList.get(i)).a;
        }
        CharSequence charSequence = v1gVar.a;
        int iR = jz1.R(0, charSequence.length(), charSequence);
        v1g v1gVarA = v1gVar.a(iR, jz1.S(charSequence.length() - 1, iR, charSequence) + 1);
        vc0 vc0Var = new vc0((byte) 4);
        vc0Var.b.add(v1gVarA);
        v17Var.e(vc0Var, jwgVar);
        return jwgVar;
    }
}
