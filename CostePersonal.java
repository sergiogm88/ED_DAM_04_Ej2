public class CostePersonal {

    private static final float PRECIO_HORA_EXTRA = 20f;

    static float costeDelPersonal(Trabajador[] trabajadores) {
        float costeFinal = 0;

        // Eliminamos la declaración de 'trabajador' de aquí arriba
        for (Trabajador trabajador : trabajadores) {
            costeFinal += trabajador.getNomina();

            if (esPersonalOperativo(trabajador)) {
                costeFinal += (trabajador.getHorasExtras() * PRECIO_HORA_EXTRA);
            }
        }
        return costeFinal;
    }

    private static boolean esPersonalOperativo(Trabajador t) {
        return t.getTipoTrabajador() != Trabajador.DIRECTOR &&
                t.getTipoTrabajador() != Trabajador.SUBDIRECTOR;
    }
}