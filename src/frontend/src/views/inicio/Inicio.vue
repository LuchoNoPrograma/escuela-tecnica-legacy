<script setup lang="ts">
import 'aos/dist/aos.css';
import AOS from 'aos';
import { onMounted, ref } from 'vue';

import InicioMenu from '@/views/inicio/InicioMenu.vue';
import InicioBanner from '@/views/inicio/InicioBanner.vue';
import InicioInfo from '@/views/inicio/InicioInfo.vue';
import InicioNoticia from '@/views/inicio/InicioNoticia.vue';
import InicioCursos from '@/views/inicio/InicioCursos.vue';
import CardCursosConPreinscripcionCerrada from '@/views/inicio/CardCursosConPreinscripcionCerrada.vue';
// Importa tu nuevo footer en lugar del antiguo
import ImprovedFooter from '@/views/inicio/ImproveFooter.vue';

import { VApp, VMain, VContainer, VRow, VCol, VBtn, VIcon, VResponsive, VTextField } from 'vuetify/components';

// WhatsApp flotante original
const whatsappPhone = '59174771457';
const whatsappMessage =
  'ESCUELA TÉCNICA: Hola, ¿podrían enviarme más información sobre los cursos disponibles y sus planes de estudios? Gracias.';
const buttonText = 'ESCRIBENOS!';
const whatsappLink = `https://web.whatsapp.com/send?phone=${whatsappPhone}&text=${encodeURIComponent(whatsappMessage)}`;

// Sección “Contáctanos”
const facebookLink = 'https://www.facebook.com/share/16VPwi9bgz/?mibextid=wwXIfr';
const contactWsPhone = '59174775853';
const contactWsLink = `https://web.whatsapp.com/send?phone=${contactWsPhone}`;
const tiktokLink = 'https://www.tiktok.com/@cpeyfp.uap?_t=ZM-8wlEqPThz30&_r=1';

// Hover states
const fbHover = ref(false);
const wsHover = ref(false);
const ttHover = ref(false);

// Suscripción
const email = ref<string>('');
function onSubscribe() {
  console.log('Email suscrito:', email.value);
  // TODO: enviar a tu API
}

onMounted(() => {
  AOS.init();
});
</script>

<template>
  <VApp>
    <InicioMenu />
    <VMain class="ma-0">
      <!-- Banner e Info -->
      <InicioBanner />
      <div id="sobre-nosotros"></div>
      <InicioInfo />

      <!-- Noticias y Cursos -->
      <InicioNoticia />
      <InicioCursos />
      <CardCursosConPreinscripcionCerrada />

      <!-- Sección “Suscríbete” -->
      <section class="subscribe-section pa-12">
        <VContainer>
          <VRow justify="center">
            <VCol cols="12" md="6" class="text-center">
              <h2 class="mb-4">Suscríbete a nuestras noticias</h2>
              <p class="subtitle-1 mb-4">Recibe en tu correo eventos y novedades.</p>
              <VTextField v-model="email" label="Tu correo electrónico" outlined class="mx-auto" />
              <VBtn color="primary" class="mt-4" @click="onSubscribe"> Suscribirse </VBtn>
            </VCol>
          </VRow>
        </VContainer>
      </section>

      <!-- Sección “Contáctanos” -->
      <section class="contact-section pa-12">
        <VContainer>
          <VRow justify="center">
            <VCol cols="12" class="text-center">
              <h2 class="contact-title mb-6">SIGUENOS EN NUESTRAS REDES SOCIALES</h2>
              <div class="contact-buttons">
                <!-- Facebook -->
                <VBtn
                  icon
                  large
                  :href="facebookLink"
                  target="_blank"
                  elevation="4"
                  @mouseover="fbHover = true"
                  @mouseleave="fbHover = false"
                >
                  <VIcon size="48" :class="{ 'bounce-animation': fbHover }" color="blue darken-2"> mdi-facebook </VIcon>
                </VBtn>
                <!-- WhatsApp secundario -->
                <VBtn
                  icon
                  large
                  :href="contactWsLink"
                  target="_blank"
                  elevation="4"
                  @mouseover="wsHover = true"
                  @mouseleave="wsHover = false"
                >
                  <VIcon size="48" :class="{ 'bounce-animation': wsHover }" color="green darken-1"> mdi-whatsapp </VIcon>
                </VBtn>
                <!-- TikTok-->
                <VBtn
                  icon
                  large
                  class="tiktok-btn"
                  :href="tiktokLink"
                  target="_blank"
                  elevation="4"
                  @mouseover="ttHover = true"
                  @mouseleave="ttHover = false"
                >
                  <img
                    src="https://cdn.jsdelivr.net/npm/simple-icons@v7/icons/tiktok.svg"
                    alt="TikTok"
                    class="social-icon"
                    :class="{ 'bounce-animation': ttHover }"
                  />
                </VBtn>
              </div>
            </VCol>
          </VRow>
        </VContainer>
      </section>

      <!-- Mapa con ubicación -->
      <section class="map-section">
        <VContainer fluid>
          <VRow justify="center">
            <VCol cols="12">
              <div class="map-wrapper elevation-4 rounded-lg pa-4">
                <h2 class="map-title mb-6">Encuéntranos aquí</h2>
                <VResponsive class="map-responsive">
                  <iframe
                    src="https://www.google.com/maps/embed?pb=!1m14!1m12!1m3!1d192.4880661075755!2d-68.76001954691633!3d-11.034980403102493!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!5e1!3m2!1ses-419!2sbo!4v1748523905459!5m2!1ses-419!2sbo"
                    width="100%"
                    height="100%"
                    style="border: 0"
                    allowfullscreen
                    loading="lazy"
                    referrerpolicy="no-referrer-when-downgrade"
                  ></iframe>
                </VResponsive>
              </div>
            </VCol>
          </VRow>
        </VContainer>
      </section>

      <!--ImprovedFooter-->
      <ImprovedFooter />

      <!-- Botón flotante de WhatsApp original -->
      <a :href="whatsappLink" class="qlwapp-toggle" target="_blank">
        <VIcon size="28">mdi-whatsapp</VIcon>
        <span class="qlwapp-text ml-2">{{ buttonText }}</span>
      </a>
    </VMain>
  </VApp>
</template>

<style scoped lang="scss">
// Sección Suscríbete
.subscribe-section {
  background-color: #f9f9f9;
  text-align: center;
  padding-bottom: 64px;
}

// Sección Contáctanos
.contact-section {
  background-color: #d43b15;
  padding: 64px 0;
  color: white;
}
.contact-title {
  font-size: 2rem;
  font-weight: 700;
  letter-spacing: 1px;
  text-transform: uppercase;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.3);
}
.contact-buttons {
  display: inline-flex;
  gap: 24px;
  align-items: center;
}
.tiktok-btn {
  background-color: #000 !important;
}

// Iconos sociales
.social-icon {
  width: 48px;
  height: 48px;
  filter: invert(1);
}

// Sección Mapa
.map-section {
  background: linear-gradient(to bottom, #e3f2fd, #ffffff);
  padding: 64px 0;
}
.map-wrapper {
  background: #fff;
  overflow: hidden;
}
.map-responsive {
  width: 100%;
  height: 500px;
  border-radius: 8px;
  overflow: hidden;
}
.map-title {
  background: linear-gradient(90deg, #1976d2, #42a5f5);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  font-weight: 700;
  text-align: center;
}

// Botón flotante WhatsApp
.qlwapp-toggle {
  position: fixed;
  bottom: 100px;
  right: 20px;
  z-index: 9999;
  background-color: #25d366;
  color: white;
  border-radius: 50px;
  padding: 10px 16px;
  display: flex;
  align-items: center;
  text-decoration: none;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.2);
}

// Animación bounce
.bounce-animation {
  animation: bounce 0.6s ease infinite;
}
@keyframes bounce {
  0%,
  100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-6px);
  }
}
</style>
