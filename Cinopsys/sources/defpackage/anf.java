package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class anf implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ anf(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                return new le0(mmf.a);
            case 1:
                return new le0(qqf.a);
            case 2:
                return new le0(ocg.a);
            case 3:
                return new le0(x2f.a);
            case 4:
                return new le0(sgf.a);
            case 5:
                return new le0(sgf.a);
            case 6:
                return new le0(sgf.a);
            case 7:
                return mtf.Companion.serializer();
            case 8:
                return jtf.Companion.serializer();
            case 9:
                return ptf.Companion.serializer();
            case 10:
                return i0g.Companion.serializer();
            case 11:
                i0g[] i0gVarArrValues = i0g.values();
                i0gVarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.ui.screens.profile.social.SocialListType", (Enum[]) i0gVarArrValues);
            case 12:
                return tl8.B(Boolean.FALSE);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return tl8.B(Boolean.FALSE);
            case 14:
                return tl8.B(Boolean.FALSE);
            case 15:
                return new le0(new k8b());
            case 16:
                return t74.Companion.serializer();
            case 17:
                return new bka(ny2.Companion.serializer(m5b.a));
            case 18:
                throw tb2.f("Unexpected call to default provider");
            case 19:
                return tl8.B(Boolean.FALSE);
            case 20:
            case 21:
            case 24:
                return Float.valueOf(1.0f);
            case 22:
                return tl8.B(null);
            case 23:
                return tl8.B(Boolean.FALSE);
            case 25:
                return tl8.B(Boolean.FALSE);
            case 26:
                return v8g.a(new u8g(-219507188563968L, -64710545671979008L, -59341548789170176L, -4294967296L, true, false, false));
            case 27:
                return tl8.B(Boolean.FALSE);
            case 28:
                return tl8.B(ryg.t);
            default:
                return tl8.B(Boolean.FALSE);
        }
    }
}
