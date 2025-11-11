import '@/assets/css/tailwind.css';
import '@/assets/scss/style.scss';
import es from 'moment/dist/locale/es';

import { createApp } from 'vue';

import App from './App.vue';
import { router } from './router/router';
import vuetify from './plugins/vuetify';
import VueApexCharts from 'vue3-apexcharts';
import VueTablerIcons from 'vue-tabler-icons';
import Vue3Marquee from 'vue3-marquee';
import Antd from 'ant-design-vue';

import Vue3Dropzone from '@jaxtheprime/vue3-dropzone';
import '@jaxtheprime/vue3-dropzone/dist/style.css';

import 'ant-design-vue/dist/reset.css';

// google-fonts
import '@fontsource/roboto/400.css';
import '@fontsource/roboto/500.css';
import '@fontsource/roboto/300.css';
import '@fontsource/roboto/700.css';

import '@fontsource/inter/400.css';
import '@fontsource/inter/500.css';
import '@fontsource/inter/600.css';
import '@fontsource/inter/700.css';

import '@fontsource/poppins/400.css';
import '@fontsource/poppins/500.css';
import '@fontsource/poppins/600.css';
import '@fontsource/poppins/700.css';

import '@fontsource/public-sans/400.css';
import '@fontsource/public-sans/500.css';
import '@fontsource/public-sans/600.css';
import '@fontsource/public-sans/700.css';

import { vMaska } from 'maska';
import print from 'vue3-print-nb';
import { createI18n } from 'vue-i18n';
import messages from '@/utils/locales/messages';
import pinia from '@/plugins/pinia';
import { sweetAlert2 } from '@/plugins/sweetAlert';
import { perfectScrollbar } from '@/plugins/perfectScrollbar';
import { useAutenticacionStore } from '@/stores/autenticacionStore';

import 'viewerjs/dist/viewer.css';
import VueViewer from 'v-viewer';
import moment from 'moment/moment';

import { MotionPlugin } from '@vueuse/motion';

const i18n = createI18n({
  locale: 'es',
  messages: messages,
  silentTranslationWarn: true,
  silentFallbackWarn: true
});

const app = createApp(App);

app.use(sweetAlert2);
app.use(router);
app.use(pinia);
app.use(MotionPlugin);
app.use(VueTablerIcons);
app.use(Antd);
app.use(print);
app.use(Vue3Marquee);
app.use(i18n);
app.use(vuetify);
app.use(VueApexCharts);
app.use(perfectScrollbar);

app.directive('maska', vMaska);

moment.locale('es', es);

app.use(VueViewer, {
  defaultOptions: {
    rotatable: false
  }
});

app.component('vue3-dropzone', Vue3Dropzone);

app.directive('has-authority', {
  mounted(el: any, binding: any) {
    if (!binding.value) return;

    const authStore = useAutenticacionStore();
    const autoridades = authStore.obtenerAutoridades();
    const autoridadesRequeridas: string[] = Array.isArray(binding.value) ? binding.value : [binding.value];

    if (!autoridadesRequeridas || autoridadesRequeridas.length === 0) return;

    if (!autoridadesRequeridas.every((autoridad) => autoridades.includes(autoridad))) {
      el.parentNode?.removeChild(el);
    }
  }
});

app.directive('has-role', {
  mounted(el: any, binding: any) {
    if (!binding.value) return;

    const authStore = useAutenticacionStore();
    const autoridades = authStore.obtenerAutoridades();

    const roles = autoridades.filter((autoridad) => autoridad.startsWith('ROLE_')).map((autoridad) => autoridad.split('ROLE_')[1]);
    const rolesRequeridos: string[] = Array.isArray(binding.value) ? binding.value : [binding.value];

    if (!rolesRequeridos || rolesRequeridos.length === 0) return;

    if (!rolesRequeridos.some((rol) => roles.includes(rol))) {
      el.parentNode?.removeChild(el);
    }
  }
});

app.directive('uppercase', {
  beforeMount(el) {
    el.addEventListener('input', (event: any) => {
      const target = event.target as HTMLInputElement;
      const uppercaseValue = target.value.toUpperCase();

      if (target.value !== uppercaseValue) {
        target.value = uppercaseValue;
        target.dispatchEvent(new Event('input', { bubbles: true, cancelable: true }));
      }
    });
  }
});

app.mount('#app');
