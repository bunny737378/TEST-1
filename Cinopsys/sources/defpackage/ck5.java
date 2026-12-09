package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ck5 {
    public static final ck5 b = new ck5();
    public static final ck5 c = new ck5();
    public static final ck5 d = new ck5();
    public final h4a a = new h4a(0, new ek5[16]);

    public static boolean b(ck5 ck5Var) {
        ck5Var.getClass();
        if (ck5Var == b) {
            ds.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        if (ck5Var == c) {
            ds.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        h4a h4aVar = ck5Var.a;
        int i = h4aVar.u;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        Object[] objArr = h4aVar.q;
        boolean z = false;
        for (int i2 = 0; i2 < i; i2++) {
            pz3 pz3Var = (ek5) objArr[i2];
            if (!((rr9) pz3Var).q.F) {
                j17.c("visitChildren called on an unattached node");
            }
            h4a h4aVar2 = new h4a(0, new rr9[16]);
            rr9 rr9Var = ((rr9) pz3Var).q;
            rr9 rr9Var2 = rr9Var.x;
            if (rr9Var2 == null) {
                rn3.p(h4aVar2, rr9Var);
            } else {
                h4aVar2.b(rr9Var2);
            }
            while (true) {
                int i3 = h4aVar2.u;
                if (i3 == 0) {
                    break;
                }
                rr9 rr9VarK = (rr9) h4aVar2.m(i3 - 1);
                if ((rr9VarK.v & 1024) == 0) {
                    rn3.p(h4aVar2, rr9VarK);
                } else {
                    while (rr9VarK != null) {
                        if ((rr9VarK.u & 1024) != 0) {
                            h4a h4aVar3 = null;
                            while (rr9VarK != null) {
                                if (rr9VarK instanceof lk5) {
                                    if (((lk5) rr9VarK).A1(7)) {
                                        z = true;
                                        break;
                                    }
                                } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                    int i4 = 0;
                                    for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                        if ((rr9Var3.u & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                rr9VarK = rr9Var3;
                                            } else {
                                                if (h4aVar3 == null) {
                                                    h4aVar3 = new h4a(0, new rr9[16]);
                                                }
                                                if (rr9VarK != null) {
                                                    h4aVar3.b(rr9VarK);
                                                    rr9VarK = null;
                                                }
                                                h4aVar3.b(rr9Var3);
                                            }
                                        }
                                    }
                                    if (i4 != 1) {
                                    }
                                }
                                rr9VarK = rn3.K(h4aVar3);
                            }
                            break;
                        }
                        rr9VarK = rr9VarK.x;
                    }
                }
            }
        }
        return z;
    }

    public final h4a a() {
        return this.a;
    }
}
