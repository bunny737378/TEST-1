package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class s3b extends u {
    public final n3b a = new n3b();
    public final vv7 b = new vv7();

    @Override // defpackage.u
    public final void a(v1g v1gVar) {
        String str;
        vv7 vv7Var = this.b;
        ArrayList arrayList = vv7Var.b;
        arrayList.add(v1gVar);
        if (vv7Var.a != 6) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(v1gVar);
            bod bodVar = new bod(arrayList2);
            while (bodVar.d()) {
                int iE = lra.E(vv7Var.a);
                if (iE == 0) {
                    vv7Var.a();
                    bodVar.m();
                    if (!bodVar.h('[')) {
                        vv7Var.a = 6;
                        vv7Var.a();
                        return;
                    } else {
                        vv7Var.a = 2;
                        vv7Var.e = new StringBuilder();
                        if (!bodVar.d()) {
                            vv7Var.e.append('\n');
                        }
                    }
                } else {
                    if (iE == 1) {
                        wpc wpcVarK = bodVar.k();
                        if (yg7.T(bodVar)) {
                            vv7Var.e.append(bodVar.c(wpcVarK, bodVar.k()).d());
                            if (!bodVar.d()) {
                                vv7Var.e.append('\n');
                            } else if (bodVar.h(']') && bodVar.h(':') && vv7Var.e.length() <= 999 && !ky4.a(vv7Var.e.toString()).isEmpty()) {
                                vv7Var.a = 3;
                                bodVar.m();
                            }
                        }
                        vv7Var.a = 6;
                        vv7Var.a();
                        return;
                    }
                    if (iE == 2) {
                        bodVar.m();
                        wpc wpcVarK2 = bodVar.k();
                        if (yg7.S(bodVar)) {
                            String strD = bodVar.c(wpcVarK2, bodVar.k()).d();
                            if (strD.startsWith("<")) {
                                strD = strD.substring(1, strD.length() - 1);
                            }
                            vv7Var.f = strD;
                            int iM = bodVar.m();
                            if (!bodVar.d()) {
                                vv7Var.i = true;
                                arrayList.clear();
                            } else if (iM == 0) {
                            }
                            vv7Var.a = 4;
                        }
                        vv7Var.a = 6;
                        vv7Var.a();
                        return;
                    }
                    if (iE != 3) {
                        if (iE == 4) {
                            wpc wpcVarK3 = bodVar.k();
                            if (yg7.U(bodVar, vv7Var.g)) {
                                vv7Var.h.append(bodVar.c(wpcVarK3, bodVar.k()).d());
                                if (bodVar.d()) {
                                    bodVar.g();
                                    bodVar.m();
                                    if (bodVar.d()) {
                                        vv7Var.h = null;
                                    } else {
                                        vv7Var.i = true;
                                        arrayList.clear();
                                        vv7Var.a = 1;
                                    }
                                } else {
                                    vv7Var.h.append('\n');
                                }
                            } else {
                                vv7Var.h = null;
                            }
                            vv7Var.a = 6;
                            vv7Var.a();
                            return;
                        }
                        switch (vv7Var.a) {
                            case 1:
                                str = "START_DEFINITION";
                                break;
                            case 2:
                                str = "LABEL";
                                break;
                            case 3:
                                str = "DESTINATION";
                                break;
                            case 4:
                                str = "START_TITLE";
                                break;
                            case 5:
                                str = "TITLE";
                                break;
                            case 6:
                                str = "PARAGRAPH";
                                break;
                            default:
                                str = "null";
                                break;
                        }
                        ds.r("Unknown parsing state: ".concat(str));
                        return;
                    }
                    bodVar.m();
                    if (bodVar.d()) {
                        vv7Var.g = (char) 0;
                        char cJ = bodVar.j();
                        if (cJ == '\"' || cJ == '\'') {
                            vv7Var.g = cJ;
                        } else if (cJ == '(') {
                            vv7Var.g = ')';
                        }
                        if (vv7Var.g != 0) {
                            vv7Var.a = 5;
                            vv7Var.h = new StringBuilder();
                            bodVar.g();
                            if (!bodVar.d()) {
                                vv7Var.h.append('\n');
                            }
                        } else {
                            vv7Var.a = 1;
                        }
                    } else {
                        vv7Var.a = 1;
                    }
                }
            }
        }
    }

    @Override // defpackage.u
    public final void b(y1g y1gVar) {
        this.b.d.add(y1gVar);
    }

    @Override // defpackage.u
    public final void e() {
        n3b n3bVar;
        vv7 vv7Var = this.b;
        vv7Var.a();
        ArrayList arrayList = vv7Var.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            n3bVar = this.a;
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            uv7 uv7Var = (uv7) obj;
            uv7Var.i();
            xba xbaVar = n3bVar.d;
            uv7Var.d = xbaVar;
            if (xbaVar != null) {
                xbaVar.e = uv7Var;
            }
            uv7Var.e = n3bVar;
            n3bVar.d = uv7Var;
            xba xbaVar2 = n3bVar.a;
            uv7Var.a = xbaVar2;
            if (uv7Var.d == null) {
                xbaVar2.b = uv7Var;
            }
        }
        ArrayList arrayList2 = vv7Var.b;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(arrayList2);
        if (arrayList3.isEmpty()) {
            n3bVar.i();
        } else {
            n3bVar.g(vv7Var.d);
        }
    }

    @Override // defpackage.u
    public final aj1 f() {
        return this.a;
    }

    @Override // defpackage.u
    public final List g() {
        gz3 gz3Var = new gz3();
        vv7 vv7Var = this.b;
        vv7Var.a();
        ArrayList arrayList = vv7Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uv7 uv7Var = (uv7) obj;
            gz3Var.a.putIfAbsent(ky4.a(uv7Var.g), uv7Var);
        }
        Object[] objArr = {gz3Var};
        ArrayList arrayList2 = new ArrayList(1);
        Object obj2 = objArr[0];
        Objects.requireNonNull(obj2);
        arrayList2.add(obj2);
        return Collections.unmodifiableList(arrayList2);
    }

    @Override // defpackage.u
    public final void i(v17 v17Var) {
        ArrayList arrayList = this.b.b;
        vc0 vc0Var = new vc0((byte) 4);
        ArrayList arrayList2 = vc0Var.b;
        arrayList2.addAll(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        v17Var.e(vc0Var, this.a);
    }

    @Override // defpackage.u
    public final bj1 j(de4 de4Var) {
        if (de4Var.i) {
            return null;
        }
        return bj1.a(de4Var.c);
    }
}
