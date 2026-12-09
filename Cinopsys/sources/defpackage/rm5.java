package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rm5 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ rm5(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return new ml7(0, 0);
            case 1:
                return 0;
            case 2:
                return x76.a;
            case 3:
                return Float.valueOf(1.0f);
            case 4:
                de6[] de6VarArrValues = de6.values();
                de6VarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.core.database.entity.HiddenSection", (Enum[]) de6VarArrValues);
            case 5:
                return wh9.Companion.serializer();
            case 6:
                return new le0(ynb.a);
            case 7:
                return new le0(ynb.a);
            case 8:
                return new le0(tob.a);
            case 9:
                return new le0(ynb.a);
            case 10:
                return new le0(ynb.a);
            case 11:
                return new le0(tob.a);
            case 12:
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new LinkedHashMap();
            case 14:
                return new bka(ny2.Companion.serializer(d5b.a));
            case 15:
                return new bka(ny2.Companion.serializer(g5b.a));
            case 16:
                return wh9.Companion.serializer();
            case 17:
                return dw6.Companion.serializer();
            case 18:
                dw6[] dw6VarArrValues = dw6.values();
                dw6VarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.ui.screens.detail.image.ImageType", (Enum[]) dw6VarArrValues);
            case 19:
                return tl8.B(dw6.u);
            case 20:
                return Long.valueOf(System.nanoTime());
            case 21:
                return 3;
            case 22:
                return new le0(ge7.a);
            case 23:
                return new le0(je7.a);
            case 24:
                return new fp7(new int[]{0}, new int[]{0});
            case 25:
                return woiVar;
            case 26:
                return new le0(ocg.a);
            case 27:
                return new rw7((byte) 4);
            case 28:
                return woiVar;
            default:
                return new ml7(0, 0);
        }
    }
}
