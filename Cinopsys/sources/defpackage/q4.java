package defpackage;

import java.text.BreakIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class q4 extends p4 {
    public static q4 e;
    public static q4 f;
    public static q4 g;
    public static final xad h = xad.t;
    public static final xad i = xad.q;
    public final /* synthetic */ byte c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q4(byte b) {
        super((byte) 0);
        this.c = b;
    }

    @Override // defpackage.p4
    public final int[] g(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = l().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        e77.X("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            e77.X("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i2);
                        if (iFollowing != -1) {
                            return j(i2, iFollowing);
                        }
                        return null;
                    }
                    if (breakIterator2 == null) {
                        e77.X("impl");
                        throw null;
                    }
                    i2 = breakIterator2.following(i2);
                } while (i2 != -1);
                return null;
            case 1:
                if (l().length() <= 0 || i2 >= l().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (!y(i2) && (!y(i2) || (i2 != 0 && y(i2 - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        e77.X("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    e77.X("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i2);
                if (iFollowing2 == -1 || !x(iFollowing2)) {
                    return null;
                }
                return j(i2, iFollowing2);
            default:
                if (l().length() <= 0 || i2 >= l().length()) {
                    return null;
                }
                u4h u4hVar = (u4h) this.d;
                xad xadVar = h;
                if (i2 < 0) {
                    if (u4hVar == null) {
                        e77.X("layoutResult");
                        throw null;
                    }
                    iD = u4hVar.b.d(0);
                } else {
                    if (u4hVar == null) {
                        e77.X("layoutResult");
                        throw null;
                    }
                    int iD2 = u4hVar.b.d(i2);
                    iD = v(iD2, xadVar) == i2 ? iD2 : iD2 + 1;
                }
                u4h u4hVar2 = (u4h) this.d;
                if (u4hVar2 == null) {
                    e77.X("layoutResult");
                    throw null;
                }
                if (iD < u4hVar2.b.f) {
                    return j(v(iD, xadVar), v(iD, i) + 1);
                }
                return null;
        }
    }

    @Override // defpackage.p4
    public final void m(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    e77.X("impl");
                    throw null;
                }
            case 1:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    e77.X("impl");
                    throw null;
                }
            default:
                super.m(str);
                return;
        }
    }

    @Override // defpackage.p4
    public final int[] r(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = l().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        e77.X("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            e77.X("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i2);
                        if (iPreceding != -1) {
                            return j(iPreceding, i2);
                        }
                        return null;
                    }
                    if (breakIterator2 == null) {
                        e77.X("impl");
                        throw null;
                    }
                    i2 = breakIterator2.preceding(i2);
                } while (i2 != -1);
                return null;
            case 1:
                int length2 = l().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (i2 > 0 && !y(i2 - 1) && !x(i2)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        e77.X("impl");
                        throw null;
                    }
                    i2 = breakIterator3.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    e77.X("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator4.preceding(i2);
                if (iPreceding2 == -1 || !y(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !y(iPreceding2 - 1)) {
                    return j(iPreceding2, i2);
                }
                return null;
            default:
                if (l().length() <= 0 || i2 <= 0) {
                    return null;
                }
                int length3 = l().length();
                u4h u4hVar = (u4h) this.d;
                xad xadVar = i;
                if (i2 > length3) {
                    if (u4hVar == null) {
                        e77.X("layoutResult");
                        throw null;
                    }
                    iD = u4hVar.b.d(l().length());
                } else {
                    if (u4hVar == null) {
                        e77.X("layoutResult");
                        throw null;
                    }
                    int iD2 = u4hVar.b.d(i2);
                    iD = v(iD2, xadVar) + 1 == i2 ? iD2 : iD2 - 1;
                }
                if (iD >= 0) {
                    return j(v(iD, h), v(iD, xadVar) + 1);
                }
                return null;
        }
    }

    public final int v(int i2, xad xadVar) {
        u4h u4hVar = (u4h) this.d;
        if (u4hVar == null) {
            e77.X("layoutResult");
            throw null;
        }
        int iJ = u4hVar.j(i2);
        u4h u4hVar2 = (u4h) this.d;
        if (u4hVar2 == null) {
            e77.X("layoutResult");
            throw null;
        }
        xad xadVarK = u4hVar2.k(iJ);
        u4h u4hVar3 = (u4h) this.d;
        if (xadVar != xadVarK) {
            if (u4hVar3 != null) {
                return u4hVar3.j(i2);
            }
            e77.X("layoutResult");
            throw null;
        }
        if (u4hVar3 != null) {
            return u4hVar3.b.c(i2, false) - 1;
        }
        e77.X("layoutResult");
        throw null;
    }

    public final void w(String str, u4h u4hVar) {
        this.a = str;
        this.d = u4hVar;
    }

    public final boolean x(int i2) {
        if (i2 <= 0 || !y(i2 - 1)) {
            return false;
        }
        return i2 == l().length() || !y(i2);
    }

    public final boolean y(int i2) {
        if (i2 < 0 || i2 >= l().length()) {
            return false;
        }
        return Character.isLetterOrDigit(l().codePointAt(i2));
    }
}
