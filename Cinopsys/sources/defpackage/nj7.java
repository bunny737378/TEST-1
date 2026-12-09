package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class nj7 extends pv5 {
    public static final int CHILDREN_FIELD_NUMBER = 7;
    private static final nj7 DEFAULT_INSTANCE;
    public static final int HASACTION_FIELD_NUMBER = 9;
    public static final int HAS_IMAGE_ALPHA_FIELD_NUMBER = 12;
    public static final int HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER = 11;
    public static final int HAS_IMAGE_DESCRIPTION_FIELD_NUMBER = 10;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 4;
    public static final int IDENTITY_FIELD_NUMBER = 8;
    public static final int IMAGE_SCALE_FIELD_NUMBER = 6;
    private static volatile r4b PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VERTICAL_ALIGNMENT_FIELD_NUMBER = 5;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private h67 children_ = yfc.v;
    private boolean hasAction_;
    private boolean hasImageAlpha_;
    private boolean hasImageColorFilter_;
    private boolean hasImageDescription_;
    private int height_;
    private int horizontalAlignment_;
    private int identity_;
    private int imageScale_;
    private int type_;
    private int verticalAlignment_;
    private int width_;

    static {
        nj7 nj7Var = new nj7();
        DEFAULT_INSTANCE = nj7Var;
        pv5.j(nj7.class, nj7Var);
    }

    public static nj7 n() {
        return DEFAULT_INSTANCE;
    }

    public static mj7 o() {
        return (mj7) DEFAULT_INSTANCE.b();
    }

    @Override // defpackage.pv5
    public final Object c(int i) {
        r4b mv5Var;
        switch (lra.E(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new uxc(DEFAULT_INSTANCE, "\u0000\f\u0000\u0000\u0001\f\f\u0000\u0001\u0000\u0001\f\u0002\f\u0003\f\u0004\f\u0005\f\u0006\f\u0007\u001b\b\f\t\u0007\n\u0007\u000b\u0007\f\u0007", new Object[]{"type_", "width_", "height_", "horizontalAlignment_", "verticalAlignment_", "imageScale_", "children_", nj7.class, "identity_", "hasAction_", "hasImageDescription_", "hasImageColorFilter_", "hasImageAlpha_"});
            case 3:
                return new nj7();
            case 4:
                return new mj7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r4b r4bVar = PARSER;
                if (r4bVar != null) {
                    return r4bVar;
                }
                synchronized (nj7.class) {
                    mv5Var = PARSER;
                    if (mv5Var == null) {
                        mv5Var = new mv5();
                        PARSER = mv5Var;
                    }
                    break;
                }
                return mv5Var;
            default:
                vbd.i();
                return null;
        }
    }

    public final void m(ArrayList arrayList) {
        h67 h67VarC = this.children_;
        if (!((z2) h67VarC).q) {
            int size = h67VarC.size();
            h67VarC = h67VarC.c(size == 0 ? 10 : size << 1);
            this.children_ = h67VarC;
        }
        jv5.a(arrayList, h67VarC);
    }

    public final void p(boolean z) {
        this.hasAction_ = z;
    }

    public final void q(boolean z) {
        this.hasImageAlpha_ = z;
    }

    public final void r(boolean z) {
        this.hasImageColorFilter_ = z;
    }

    public final void s(boolean z) {
        this.hasImageDescription_ = z;
    }

    public final void t(gj7 gj7Var) {
        this.height_ = gj7Var.a();
    }

    public final void u(hj7 hj7Var) {
        if (hj7Var != hj7.w) {
            this.horizontalAlignment_ = hj7Var.q;
        } else {
            ds.i("Can't get the number of an unknown enum value.");
        }
    }

    public final void v() {
        this.identity_ = 1;
    }

    public final void w(fj7 fj7Var) {
        if (fj7Var != fj7.w) {
            this.imageScale_ = fj7Var.q;
        } else {
            ds.i("Can't get the number of an unknown enum value.");
        }
    }

    public final void x(oj7 oj7Var) {
        if (oj7Var != oj7.H) {
            this.type_ = oj7Var.q;
        } else {
            oj7Var.getClass();
            ds.i("Can't get the number of an unknown enum value.");
        }
    }

    public final void y(pj7 pj7Var) {
        if (pj7Var != pj7.w) {
            this.verticalAlignment_ = pj7Var.q;
        } else {
            ds.i("Can't get the number of an unknown enum value.");
        }
    }

    public final void z(gj7 gj7Var) {
        this.width_ = gj7Var.a();
    }
}
